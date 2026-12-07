package stage.ifm.entities;

import stage.ifm.enums.TypeSite;

public class Site {
    private String code;
    private String nom;
    private TypeSite typeSite;

    public Site(String code, String nom, TypeSite typeSite) {
        this.code = code;
        this.nom = nom;
        this.typeSite = typeSite;
    }

    public Site() {
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public TypeSite getTypeSite() {
        return typeSite;
    }

    public void setTypeSite(TypeSite typeSite) {
        this.typeSite = typeSite;
    }

    @Override
    public String toString() {
        return "Site{" +
                "code='" + code + '\'' +
                ", nom='" + nom + '\'' +
                ", typeSite=" + typeSite +
                '}';
    }
}
