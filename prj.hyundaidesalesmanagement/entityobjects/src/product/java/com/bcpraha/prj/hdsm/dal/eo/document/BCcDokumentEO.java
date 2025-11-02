package com.bcpraha.prj.hdsm.dal.eo.document;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Size;

import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcDokumentEO}
 * </p>
 * <p>
 * Description: Documents that serve as Aktionsbedingungen or uploaded documents for Vorgang
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author martin.krcmar
 * @date 14.9.2010 13:09:59
 * @version $Rev: 5181 $
 */
@Entity
@Table(name = BCcgDbMetadata.DOKUMENT_ENTITY.ENTITY_NAME)
public class BCcDokumentEO extends BCcCommonPersistentEO implements Serializable, Cloneable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.DOKUMENT_ENTITY.ID_DOKUMENT__NAME)
	private Long idDokument;

	@Column(name = BCcgDbMetadata.DOKUMENT_ENTITY.NAME__NAME)
	@Size(max = BCcgDbMetadata.DOKUMENT_ENTITY.NAME__LENGTH)
	private String dokName;

	@Column(name = BCcgDbMetadata.DOKUMENT_ENTITY.ERWEITERUNG__NAME)
	@Size(max = BCcgDbMetadata.DOKUMENT_ENTITY.ERWEITERUNG__LENGTH)
	private String erweiterung;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.DOKUMENT_ENTITY.DATUM__NAME)
	private Date dokDatum;

	@Lob
	@Column(name = BCcgDbMetadata.DOKUMENT_ENTITY.DATEI__NAME)
	private byte[] dokDatei;

	@Column(name = BCcgDbMetadata.DOKUMENT_ENTITY.IST_TEMPORAL__NAME)
	private Boolean istTemporal;

	@Column(name = BCcgDbMetadata.DOKUMENT_ENTITY.KOMPRESSION_TYP__NAME)
	private String kompressionTyp;

	/**
	 * The default constructor
	 */
	public BCcDokumentEO() {}

	/**
	 * @return the unique identifier of the record
	 */
	public Long getIdDokument() {
		return this.idDokument;
	}

	/**
	 * @return the name of the document
	 */
	public String getDokName() {
		return this.dokName;
	}

	public void setDokName(String dokName) {
		this.dokName = dokName;
	}

	/**
	 * @return the erweiterung
	 */
	public String getErweiterung() {
		return erweiterung;
	}

	/**
	 * @param aErweiterung the erweiterung
	 */
	public void setErweiterung(String aErweiterung) {
		erweiterung = aErweiterung;
	}

//	/**
//	 * @param aFullName the fullName
//	 */
//	public void setFullName(String aFullName) {
//		fullName = aFullName;
//	}

	/**
	 * @return the date when the document was uploaded
	 */
	public Date getDokDatum() {
		return BCsDateUtils.createCopy(this.dokDatum);
	}

	public void setDokDatum(Date dokDatum) {
		this.dokDatum = dokDatum;
	}

	/**
	 * @return the file
	 */
	public byte[] getDokDatei() {
		return this.dokDatei;
	}

	public void setDokDatei(byte[] dokDatei) {
		this.dokDatei = dokDatei;
	}

	/**
	 * @return flag whether the file is temporal
	 */
	public Boolean getIstTemporal() {
		return this.istTemporal;
	}

	public void setIstTemporal(Boolean istTemporal) {
		this.istTemporal = istTemporal;
	}

//	/**
//	 * @return the fullName of the document
//	 */
//	public String getFullName() {
//		return fullName;
//	}

	/**
	 * @return the kompressionTyp
	 */
	public String getKompressionTyp() {
		return kompressionTyp;
	}

	/**
	 * @param aKompressionTyp the kompressionTyp
	 */
	public void setKompressionTyp(String aKompressionTyp) {
		kompressionTyp = aKompressionTyp;
	}

	@Override
	protected Object getBusinessKey() {
		return this.getIdDokument();
	}

	/**
	 * The generated serial version UID
	 */
	private static final long serialVersionUID = -6049440985074659288L;
}
