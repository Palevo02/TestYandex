package POJO.InnerClass;

import POJO.ResponseSuccessDisk;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@NoArgsConstructor
@Getter
@Setter
public class Item {
    public String path;
    public String type;
    public String name;
    public Date created;
    public Date modified;
    public String resource_id;
    public long revision;
    public CommentIds comment_ids;
    public Exif exif;
}
