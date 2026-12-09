package earth.tobi.urlshortener.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "url")
public class Url {
    @Id
    @Column(name = "name")
    private String name;

    @Column(name = "url")
    private String url;


    public Url(String url, String name) {
        this.url = url;
        this.name = name;
    }

    public Url() {

    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
