package org.firstinspires.ftc.teamcode

import com.pedropathing.math.Pose
import com.qualcomm.robotcore.hardware.HardwareMap
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.gamepad.GamepadEx
import org.firstinspires.ftc.robotcore.external.Supplier
import org.firstinspires.ftc.robotcore.external.Telemetry
import org.firstinspires.ftc.teamcode.subsystems.Hood.Hood
import org.firstinspires.ftc.teamcode.subsystems.Intake.Intake
import org.firstinspires.ftc.teamcode.subsystems.arm.Arm
import org.firstinspires.ftc.teamcode.subsystems.exampleSubsystem.ExampleSubsystem
import org.firstinspires.ftc.teamcode.subsystems.shooter.Shooter
import org.firstinspires.ftc.teamcode.subsystems.tankDrive.TankDrive
import org.firstinspires.ftc.teamcode.utils.Alliance
import org.firstinspires.ftc.teamcode.utils.Angle
import org.firstinspires.ftc.teamcode.utils.TecDroidRobot
import org.firstinspires.ftc.teamcode.utils.extensions.circle
import org.firstinspires.ftc.teamcode.utils.extensions.onFalse
import org.firstinspires.ftc.teamcode.utils.extensions.onTrue
import org.firstinspires.ftc.teamcode.utils.extensions.x
import java.util.function.DoubleSupplier

class Robot(
    private val alliance: Alliance,
    private val hardwareMap: HardwareMap,
    private val controller: GamepadEx,
    telemetry: Telemetry
): TecDroidRobot(telemetry, hardwareMap) {

    private lateinit var exampleSubsystem: ExampleSubsystem
    private lateinit var tankDrive: TankDrive
    private lateinit var arm: Arm
    private lateinit var hood: Hood
    private lateinit var intake: Intake
    private lateinit var shooter: Shooter

    init {
        subsystemInitialization()
    }

    /* Initialize your subsystems and follower here */
    override fun subsystemInitialization() {
        exampleSubsystem = ExampleSubsystem(hardwareMap)
        arm = Arm(hardwareMap)
        hood = Hood(hardwareMap)
        intake = Intake(hardwareMap)
        shooter = Shooter(hardwareMap)
    }

    /* Runs indefinitely after the init button on the DS is pressed. Stops when play button is pressed */
    override fun initLoop() {}

    /* Initialize your teleop controller commands here */
    override fun initTeleOp() {
        // Chassis default command

        // Build Commands:
        // controller.button().onTrue(Command)


        controller.circle()
            .onTrue(InstantCommand({arm.setAngleCMD(Angle.fromDegrees(30.0))}))

        controller.x()
            .onTrue(InstantCommand({intake.turnOnIntakeCMD()}))
            .onFalse(InstantCommand({intake.turnOffIntakeCMD()}))

        tankDrive.defaultCommand = tankDrive.driveCMD(
            { controller.leftY },
            { controller.rightX })
    }

    /* Initialize your auto commands here, set chassis alliance and starting pose */
    override fun initAuto(startingPose: Pose) {}

    /* When the teleop ends, declare what to do */
    override fun onEnd() {}

    /* Print telemetry using the pTelemetry object on RobotConstants.Telemetry. It will be printed on both Panels and Driver Hub */
    override fun printTelemetry() {
        pTelemetry.addData("Robot Pose", 1.0)
    }

    /**
     * @return the Pedro's Follower
     */

    /* Common method to follow any path */
    override fun followPathCMD(
        path: com.pedropathing.paths.Path,
        holdEnd: Boolean,
        maxPower: Double
    ): Command {
        return InstantCommand()
    }
}