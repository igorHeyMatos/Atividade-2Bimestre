import java.util.*;

class NFeDocumento {
    String xml; 
    Map<String, Object> campos = new HashMap<>(); 

    public NFeDocumento(String xml) {
        this.xml = xml;
    }

    @Override
    public String toString() {
        return "NFeDocumento{" + "xml='" + xml + '\'' + ", campos=" + campos + '}';
    }
}