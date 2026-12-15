package org.firstinspires.ftc.teamcode.autonomus;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous
public class ShootAndPark extends OpMode {
    Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(58.9808, 8.263, 90);
    private final Pose StartToPark = poseFactory.of(10.0607, 118.3225, 270);
    private final Pose StartToParkControl = poseFactory.of(25.0696, 14.9916, 0);

    public Path startToParkPath() {
        return Paths.curve(start, StartToParkControl, StartToPark).constant(StartToPark);
    }

    @Override
    public void init() {
        Scheduler.reset();

        follower = Constants.create(hardwareMap);
        follower.setPose(start);
    }

    @Override
    public void start() {
        schedule(follow(follower, startToParkPath()));
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
    }
}
