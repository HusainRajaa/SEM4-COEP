public class OldBox {
Object data;
public OldBox(Object data) {
this.data = data;
}
public Object getData() {
return data;
}

public static void main(String args[]){
OldBox intBox = new OldBox(42);
int x = (Integer) intBox.getData();
OldBox strBox = new OldBox("hi");
String s = (String) strBox.getData();
int y = (Integer) strBox.getData();
intBox = strBox;
}
}