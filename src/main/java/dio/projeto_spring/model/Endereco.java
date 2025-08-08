package dio.projeto_spring.model;


import jakarta.persistence.Embeddable;




// todas essas linhas de código foram geradas por meio do jsonschema2pojo.org (recomendação do p´róprio professor)
@Embeddable
public class Endereco {


private String cep;
private String logradouro;
private String complemento;
private String unidade;
private String bairro;
private String localidade;
private String uf;
private String estado;
private String regiao;
private String ibge;
private String gia;
private String ddd;
private String siafi;

public Endereco() {
}

public Endereco(String cep, String logradouro, String complemento, String unidade, String bairro, String localidade, String uf, String estado, String regiao, String ibge, String gia, String ddd, String siafi) {
super();
this.cep = cep;
this.logradouro = logradouro;
this.complemento = complemento;
this.unidade = unidade;
this.bairro = bairro;
this.localidade = localidade;
this.uf = uf;
this.estado = estado;
this.regiao = regiao;
this.ibge = ibge;
this.gia = gia;
this.ddd = ddd;
this.siafi = siafi;
}

public String getCep() {
return cep;
}

public void setCep(String cep) {
this.cep = cep;
}

public String getLogradouro() {
return logradouro;
}

public void setLogradouro(String logradouro) {
this.logradouro = logradouro;
}

public String getComplemento() {
return complemento;
}

public void setComplemento(String complemento) {
this.complemento = complemento;
}

public String getUnidade() {
return unidade;
}

public void setUnidade(String unidade) {
this.unidade = unidade;
}

public String getBairro() {
return bairro;
}

public void setBairro(String bairro) {
this.bairro = bairro;
}

public String getLocalidade() {
return localidade;
}

public void setLocalidade(String localidade) {
this.localidade = localidade;
}

public String getUf() {
return uf;
}

public void setUf(String uf) {
this.uf = uf;
}

public String getEstado() {
return estado;
}

public void setEstado(String estado) {
this.estado = estado;
}

public String getRegiao() {
return regiao;
}

public void setRegiao(String regiao) {
this.regiao = regiao;
}

public String getIbge() {
return ibge;
}

public void setIbge(String ibge) {
this.ibge = ibge;
}

public String getGia() {
return gia;
}

public void setGia(String gia) {
this.gia = gia;
}

public String getDdd() {
return ddd;
}

public void setDdd(String ddd) {
this.ddd = ddd;
}

public String getSiafi() {
return siafi;
}

public void setSiafi(String siafi) {
this.siafi = siafi;
}


@Override
public String toString() {
StringBuilder sb = new StringBuilder();
sb.append(Endereco.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
sb.append("cep");
sb.append('=');
sb.append(((this.cep == null)?"<null>":this.cep));
sb.append(',');
sb.append("logradouro");
sb.append('=');
sb.append(((this.logradouro == null)?"<null>":this.logradouro));
sb.append(',');
sb.append("complemento");
sb.append('=');
sb.append(((this.complemento == null)?"<null>":this.complemento));
sb.append(',');
sb.append("unidade");
sb.append('=');
sb.append(((this.unidade == null)?"<null>":this.unidade));
sb.append(',');
sb.append("bairro");
sb.append('=');
sb.append(((this.bairro == null)?"<null>":this.bairro));
sb.append(',');
sb.append("localidade");
sb.append('=');
sb.append(((this.localidade == null)?"<null>":this.localidade));
sb.append(',');
sb.append("uf");
sb.append('=');
sb.append(((this.uf == null)?"<null>":this.uf));
sb.append(',');
sb.append("estado");
sb.append('=');
sb.append(((this.estado == null)?"<null>":this.estado));
sb.append(',');
sb.append("regiao");
sb.append('=');
sb.append(((this.regiao == null)?"<null>":this.regiao));
sb.append(',');
sb.append("ibge");
sb.append('=');
sb.append(((this.ibge == null)?"<null>":this.ibge));
sb.append(',');
sb.append("gia");
sb.append('=');
sb.append(((this.gia == null)?"<null>":this.gia));
sb.append(',');
sb.append("ddd");
sb.append('=');
sb.append(((this.ddd == null)?"<null>":this.ddd));
sb.append(',');
sb.append("siafi");
sb.append('=');
sb.append(((this.siafi == null)?"<null>":this.siafi));
sb.append(',');
if (sb.charAt((sb.length()- 1)) == ',') {
sb.setCharAt((sb.length()- 1), ']');
} else {
sb.append(']');
}
return sb.toString();
}

@Override
public int hashCode() {
int result = 1;
result = ((result* 31)+((this.estado == null)? 0 :this.estado.hashCode()));
result = ((result* 31)+((this.ddd == null)? 0 :this.ddd.hashCode()));
result = ((result* 31)+((this.bairro == null)? 0 :this.bairro.hashCode()));
result = ((result* 31)+((this.localidade == null)? 0 :this.localidade.hashCode()));
result = ((result* 31)+((this.ibge == null)? 0 :this.ibge.hashCode()));
result = ((result* 31)+((this.unidade == null)? 0 :this.unidade.hashCode()));
result = ((result* 31)+((this.regiao == null)? 0 :this.regiao.hashCode()));
result = ((result* 31)+((this.siafi == null)? 0 :this.siafi.hashCode()));
result = ((result* 31)+((this.cep == null)? 0 :this.cep.hashCode()));
result = ((result* 31)+((this.uf == null)? 0 :this.uf.hashCode()));
result = ((result* 31)+((this.complemento == null)? 0 :this.complemento.hashCode()));
result = ((result* 31)+((this.logradouro == null)? 0 :this.logradouro.hashCode()));
result = ((result* 31)+((this.gia == null)? 0 :this.gia.hashCode()));
return result;
}

@Override
public boolean equals(Object other) {
if (other == this) {
return true;
}
if ((other instanceof Endereco) == false) {
return false;
}
Endereco rhs = ((Endereco) other);
return (((((((((((((((this.estado == rhs.estado)||((this.estado!= null)&&this.estado.equals(rhs.estado)))&&((this.ddd == rhs.ddd)||((this.ddd!= null)&&this.ddd.equals(rhs.ddd))))&&((this.bairro == rhs.bairro)||((this.bairro!= null)&&this.bairro.equals(rhs.bairro))))&&((this.localidade == rhs.localidade)||((this.localidade!= null)&&this.localidade.equals(rhs.localidade))))&&((this.ibge == rhs.ibge)||((this.ibge!= null)&&this.ibge.equals(rhs.ibge))))&&((this.unidade == rhs.unidade)||((this.unidade!= null)&&this.unidade.equals(rhs.unidade))))&&((this.regiao == rhs.regiao)||((this.regiao!= null)&&this.regiao.equals(rhs.regiao))))&&((this.siafi == rhs.siafi)||((this.siafi!= null)&&this.siafi.equals(rhs.siafi))))&&((this.cep == rhs.cep)||((this.cep!= null)&&this.cep.equals(rhs.cep))))&&((this.uf == rhs.uf)||((this.uf!= null)&&this.uf.equals(rhs.uf))))&&((this.complemento == rhs.complemento)||((this.complemento!= null)&&this.complemento.equals(rhs.complemento))))&&((this.logradouro == rhs.logradouro)||((this.logradouro!= null)&&this.logradouro.equals(rhs.logradouro))))&&((this.gia == rhs.gia)||((this.gia!= null)&&this.gia.equals(rhs.gia)))));
}

}