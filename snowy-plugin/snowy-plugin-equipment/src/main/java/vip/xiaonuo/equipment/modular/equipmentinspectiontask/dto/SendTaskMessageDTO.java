package vip.xiaonuo.equipment.modular.equipmentinspectiontask.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SendTaskMessageDTO {
    private String title;
    private String content;
    private List<String> userIds;

 }
