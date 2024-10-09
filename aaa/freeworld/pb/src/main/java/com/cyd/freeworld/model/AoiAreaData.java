package com.cyd.freeworld.model;

import com.cyd.freeworld.pb.common.Vector3;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AoiAreaData {

    //区域编号
    Integer AreaId;

    //当前行
    Integer CurrRow;

    //当前列
    Integer CurrColumn;

    //关联区域列表
    List<Integer> ConnectAreaList;

    // 包含自己和关联区域的列表
    List<Integer> AllAreaList = new ArrayList<>();

    //左上角坐标
    Double TopLeftPos_X;
    Double TopLeftPos_Y;
    Double TopLeftPos_Z;

    //右下角坐标
    Double BottomRightPos_X;
    Double BottomRightPos_Y;
    Double BottomRightPos_Z;

    Vector3 TopLeftPos;
    Vector3 BottomRightPos;

    // 可行走区域单元格宽度
    double CellWith = 0.5f;

    // 可行走区域单元格数据
    List<Integer> CellData = new ArrayList<>();

    // 本区域单元格列表
    List<AOIAreaDataCell> AreaDataCellList = new ArrayList<>();

    public void Init() {
        TopLeftPos = new Vector3()
                .setX(Float.parseFloat(TopLeftPos_X.toString()))
                .setY(Float.parseFloat(TopLeftPos_Y.toString()))
                .setZ(Float.parseFloat(TopLeftPos_Z.toString()));

        BottomRightPos = new Vector3()
                .setX(Float.parseFloat(BottomRightPos_X.toString()))
                .setY(Float.parseFloat(BottomRightPos_Y.toString()))
                .setZ(Float.parseFloat(BottomRightPos_Z.toString()));
        AllAreaList.addAll(ConnectAreaList);

        int index = 0;
        for (Integer cellDatum : CellData) {
            boolean canArrive = cellDatum == 1;
            AOIAreaDataCell aoiAreaDataCell = new AOIAreaDataCell(index++, (float) CellWith, canArrive, 30, TopLeftPos);
            AreaDataCellList.add(aoiAreaDataCell);
        }
    }

    // 返回目标点是否可到达
    public boolean canArrive(Vector3 currPos) {
        for (AOIAreaDataCell aoiAreaDataCell : AreaDataCellList) {
            if (currPos.getX() >= aoiAreaDataCell.getTopLeftPos().getX()
                    && currPos.getZ() <= aoiAreaDataCell.getTopLeftPos().getZ()
                    && currPos.getX() <= aoiAreaDataCell.getBottomRightPos().getX()
                    && currPos.getZ() >= aoiAreaDataCell.getBottomRightPos().getZ()
            ) {
                return aoiAreaDataCell.isCanArrive();
            }
        }

        return false;
    }

    @Getter
    @Setter
    public class AOIAreaDataCell {
        private Vector3 topLeftPos;
        private Vector3 bottomRightPos;

        //是否可以到达
        private boolean canArrive;

        public AOIAreaDataCell(int index, float cellWith, boolean canArrive, float aoiAreaWidth, Vector3 topLeftPos) {
            this.canArrive = canArrive;

            //单元格 单行数量
            int rowCount = (int) (aoiAreaWidth / cellWith);
            int columnCount = rowCount;

            int id = index + 1;
            int currRow = (int) Math.ceil(id / (double) columnCount);
            int currColumn = id % columnCount;


            bottomRightPos = new Vector3()
                    .setX(topLeftPos.getX() + currColumn * cellWith)
                    .setY(topLeftPos.getY() + 0)
                    .setZ(topLeftPos.getZ() + currRow * -1 * cellWith);
            this.topLeftPos = new Vector3()
                    .setX(bottomRightPos.getX() + -1 * cellWith)
                    .setY(bottomRightPos.getY() + 0)
                    .setZ(bottomRightPos.getZ() + cellWith);
        }
    }
}
