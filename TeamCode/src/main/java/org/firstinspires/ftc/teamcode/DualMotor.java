package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.bylazar.configurables.annotations.Configurable;

@Configurable


public class DualMotor {
    private DcMotor motor1, motor2;

    public DualMotor(DcMotor motor1, DcMotor motor2) {
        this.motor1 = motor1;
        this.motor2 = motor2;
    }

    // Sets both motors to the same power
    public void setPower(double power) {
        motor1.setPower(power);
        motor2.setPower(power);
    }

    // Optionally set directions independently
    public void setDirections(DcMotorSimple.Direction dir1, DcMotorSimple.Direction dir2) {
        motor1.setDirection(dir1);
        motor2.setDirection(dir2);
    }

    // You can add more shared methods if you like later (e.g. stop, setZeroPowerBehavior, etc.)
}


