package POJO;

import POJO.InnerClass.CommentIds;
import POJO.InnerClass.Embedded;
import POJO.InnerClass.Exif;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.util.Date;
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ResponseSuccessDisk {

    public String path;
    public String type;
    public String name;
    public Date created;
    public Date modified;
    public Embedded _embedded;
    public String resource_id;
    public long revision;
    public CommentIds comment_ids;
    public Exif exif;


}
