package ru.namibios.bdofishbot.bot;

import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter
public class StatSeries {

    private Timestamp changeRodStart;

    private Timestamp waitFishStart;
    private Timestamp waitFishEnd;

    private Timestamp cutFishStart;
    private Timestamp cutFishEnd;

    private Timestamp statusCutStart;
    private Timestamp statusCutEnd;
    private String statusCut;

    private Timestamp captchaStart;
    private Timestamp captchaEnd;
    private boolean recognizedCaptcha;

    private Timestamp statusCaptchaStart;
    private Timestamp statusCaptchaEnd;
    private boolean statusCaptcha;

    private Timestamp filterLootStart;
    private Timestamp filterLootEnd;

    private long unknown;
    private long usefull;
    private long confirm;
    private long trash;
    private long empty;

    private long red;
    private long gold;
    private long blue;
    private long green;
    private long gray;
    private long unknownFrame;





















    public boolean isRecognizedCaptcha() {
        return recognizedCaptcha;
    }










    public boolean isStatusCaptcha() {
        return statusCaptcha;
    }


















    public void incRedFrame() {
        red++;
    }

    public void incGoldFrame() {
        gold++;
    }

    public void incBlueFrame() {
        blue++;
    }

    public void incGreenFrame() {
        green++;
    }



    public void incGrayFrame() {
        gray++;
    }

    public void incUnknown() {
        unknown++;
    }

    public void incUsefull() {
        usefull++;
    }

    public void incConfirm() {
        confirm++;
    }



    public void incEmpty() {
        empty++;
    }

    public void incTrash() {
        trash++;
    }

    public void unknownFrame() {
        unknownFrame++;
    }


}