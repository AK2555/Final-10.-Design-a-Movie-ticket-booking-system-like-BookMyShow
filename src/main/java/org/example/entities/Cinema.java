package org.example.entities;

public class Cinema {
    private int cinemaId,cityId,screenCount,screenRow, screenColumn;

    public Cinema(int cinemaId,int cityId,int screenCount,int screenRow,int screenColumn){
        this.cinemaId=cinemaId;
        this.cityId=cityId;
        this.screenCount=screenCount;
        this.screenRow=screenRow;
        this.screenColumn=screenColumn;
    }

    public int getCinemaId() {
        return cinemaId;
    }

    public void setCinemaId(int cinemaId) {
        this.cinemaId = cinemaId;
    }

    public int getCityId() {
        return cityId;
    }

    public void setCityId(int cityId) {
        this.cityId = cityId;
    }

    public int getScreenCount() {
        return screenCount;
    }

    public void setScreenCount(int screenCount) {
        this.screenCount = screenCount;
    }

    public int getScreenRow() {
        return screenRow;
    }

    public void setScreenRow(int screenRow) {
        this.screenRow = screenRow;
    }

    public int getScreenColumn() {
        return screenColumn;
    }

    public void setScreenColumn(int screenColumn) {
        this.screenColumn = screenColumn;
    }
}
