# nixos/parts/schedulejob.nix -- Declarative NixOS timer bridge for `grain-ww sj`.
#
# Stamp: 20261230.194200 (EST)
# Role: Optional declarative systemd timer invoking `grain-ww sj run-due` on a
#       standing Grain pier. Authored purely declaratively; never auto-rebuilds.
{ config, lib, pkgs, ... }:

let
  cfg = config.services.grainSchedulejob;
in {
  options.services.grainSchedulejob = {
    enable = lib.mkEnableOption "Grain TAME schedulejob (grain-ww sj) timer";

    treeDir = lib.mkOption {
      type = lib.types.str;
      default = "/home/steward/202701-grain";
      description = "Standing Grain repository path matching .brix tree_sprig.";
    };

    user = lib.mkOption {
      type = lib.types.str;
      default = "steward";
      description = "Unprivileged pier user executing bounded sj jobs.";
    };

    interval = lib.mkOption {
      type = lib.types.str;
      default = "15min";
      description = "Monotonic wake cadence for `grain-ww sj run-due`.";
    };
  };

  config = lib.mkIf cfg.enable {
    systemd.services.grain-schedulejob = {
      description = "Grain schedulejob (grain-ww sj) bounded timer runner";
      serviceConfig = {
        Type = "oneshot";
        User = cfg.user;
        WorkingDirectory = cfg.treeDir;
        ExecStart = "${cfg.treeDir}/tools/.build/grain-ww sj run-due";
        NoNewPrivileges = true;
        PrivateTmp = true;
        ProtectSystem = "strict";
        ReadWritePaths = [ cfg.treeDir "/tmp" ];
      };
    };

    systemd.timers.grain-schedulejob = {
      description = "Periodic wake timer for Grain schedulejob (grain-ww sj)";
      wantedBy = [ "timers.target" ];
      timerConfig = {
        OnBootSec = "2min";
        OnUnitActiveSec = cfg.interval;
        Persistent = true;
        AccuracySec = "15s";
      };
    };
  };
}
