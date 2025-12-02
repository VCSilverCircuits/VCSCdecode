package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

public class DualMotorFlywheelController {

    private DcMotorEx output1;
    private DcMotorEx output2;

    double kP;
    double kI;
    double kD;
    double kF;

    private double targetVelocity = 0;
    private double lastError = 0;
    private double integralSum = 0;
    private ElapsedTime timer = new ElapsedTime();

    public DualMotorFlywheelController(HardwareMap hardwareMap,
                                       String output10,
                                       String output20) {

        output1 = hardwareMap.get(DcMotorEx.class, output10);
        output2 = hardwareMap.get(DcMotorEx.class, output20);

        output1.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        output2.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        output1.setDirection(DcMotorSimple.Direction.REVERSE);
        output2.setDirection(DcMotorSimple.Direction.FORWARD);

        timer.reset();
    }

    public DualMotorFlywheelController(DcMotorEx flywheel1, DcMotorEx flywheel2) {

    }

    public void setPIDF(double kP, double kI, double kD, double kF) {
        this.kP = kP;
        this.kI = kI;
        this.kD = kD;
        this.kF = kF;
    }

    public void setTargetVelocity(double velocity) {
        this.targetVelocity = velocity;
    }

    public double getVelocity() {
        return (output1.getVelocity() + output2.getVelocity()) / 2.0;
    }

    public void update() {
        double currentVelocity = getVelocity();
        double error = targetVelocity - currentVelocity;

        double dt = timer.seconds();
        timer.reset();

        integralSum += error * dt;
        double derivative = (error - lastError) / dt;
        lastError = error;

        double output = (kP * error)
            + (kI * integralSum)
            + (kD * derivative)
            + (kF * targetVelocity);

        output1.setPower(output);
        output2.setPower(output);
    }
}


