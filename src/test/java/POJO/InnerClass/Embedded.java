package POJO.InnerClass;

import POJO.ResponseSuccessDisk;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class Embedded {
    public String path;
    public int limit;
    public int offset;
    public String sort;
    public int total;
    public ArrayList<Item> items;
}
