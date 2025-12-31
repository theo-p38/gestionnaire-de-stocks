drop table if exists vente;
drop table if exists caracteristiqueInfos;
drop table if exists produit;
drop table if exists sallevente;
drop table if exists utilisateur;
drop table if exists adressepostale;
drop table if exists categorieproduit;

/*

drop table enchere;
drop table vente;
drop table caracteristiqueInfos;
drop table produit;
drop table sallevente;
drop table utilisateur;
drop table adressepostale;
drop table categorieproduit;

*/

create table Utilisateur(
    mail VARCHAR(50) PRIMARY KEY NOT NULL,
    motDePasse VARCHAR(50) NOT NULL,
    nom VARCHAR(50) NOT NULL ,
    prenom VARCHAR(50) NOT NULL ,
    adressePostale varchar(200) NOT NULL
);

create table CategorieProduit (
    nomCategorie varchar(50) primary key not null,
    description varchar(250)
);

create table Produit (
    idProduit int primary key not null  auto_increment,
    nomProduit varchar(150) not null,
    prixRevient double not null,
    stock int not null,
    proprietaire varchar(50) not null,
    categorie varchar(50) not null
);

create table SalleVente (
    idSalle int primary key not null auto_increment,
    nomSalle varchar(50),
    nomCategorie varchar(50) not null
);

create table Vente(
    idVente int not null auto_increment,
    salle int not null,
    duree int,
    produit int not null,
    utilisateur varchar(50) not null,
    stockVendu int,
    CONSTRAINT PK_Vente PRIMARY KEY (idVente, salle)
);

create table Enchere (
    idEnchere int not null auto_increment,
    vente int not null,
    prixAchat double not null,
    dateEnchere date not null,
    quantite int not null,
    utilisateur varchar(50) not null,
    CONSTRAINT PK_Enchere PRIMARY KEY (idEnchere, vente)
);

create table CaracteristiqueInfos (
    produit int not null,
    caracteristique varchar(50) not null,
    valeur varchar(100) not null,
    CONSTRAINT PK_CaracteristiqueInfos PRIMARY KEY (produit, caracteristique)
);