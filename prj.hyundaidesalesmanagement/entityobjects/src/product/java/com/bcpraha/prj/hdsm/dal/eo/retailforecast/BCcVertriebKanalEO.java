package com.bcpraha.prj.hdsm.dal.eo.retailforecast;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnVertriebKanalTyp;
import com.bcpraha.prj.hdsm.dal.common.retailforecast.BCcVertriebKanalTypEnumUserType;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVertriebKanalEO}
 * </p>
 * <p>
 * Description: BCcVertriebKanalEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 01.10.2020 10:44
 */
@Entity
@Table(name = BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.ENTITY_NAME)
public class BCcVertriebKanalEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.ID_VERTRIEB_KANAL__NAME, unique = true)
	private Long idVertriebKanal;

	@Nullable(BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.NAME__LENGTH)
	@Column(name = BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.NAME__NAME)
	private String name;

	@Nullable(value = BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.JAHR__NULLABLE)
	@Column(name = BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.JAHR__NAME)
	private Integer jahr;

	@Nullable(value = BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.MONAT__NULLABLE)
	@Column(name = BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.MONAT__NAME)
	private Integer monat;

	@Type(type = BCcVertriebKanalTypEnumUserType.PATH)
	@Nullable(BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.TYP__NULLABLE)
	@Column(name = BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.TYP__NAME)
	private BCnVertriebKanalTyp typ;

	@Nullable(BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.BESCHREIBUNG__NULLABLE)
	@Size(max = BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.BESCHREIBUNG__LENGTH)
	@Column(name = BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.BESCHREIBUNG__NAME)
	private String beschreibung;

	@Nullable(BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.SORTIERUNG_INDEX__NULLABLE)
	@Column(name = BCcgDbMetadata.VERTRIEB_KANAL_ENTITY.SORTIERUNG_INDEX__NAME)
	private Integer sortierungIndex;

	/**
	 * Constructs {@link BCcVertriebKanalEO}
	 */
	public BCcVertriebKanalEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getIdVertriebKanal();
	}

	/**
	 * @return the idDistrikt
	 */
	public Long getIdVertriebKanal() {
		return idVertriebKanal;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param aName the name
	 */
	public void setName(String aName) {
		name = aName;
	}

	/**
	 * @return the jahr
	 */
	public Integer getJahr() {
		return jahr;
	}

	/**
	 * @param aJahr the jahr
	 */
	public void setJahr(Integer aJahr) {
		jahr = aJahr;
	}

	/**
	 * @return the monat
	 */
	public Integer getMonat() {
		return monat;
	}

	/**
	 * @param aMonat the monat
	 */
	public void setMonat(Integer aMonat) {
		monat = aMonat;
	}

	/**
	 * @return the typ
	 */
	public BCnVertriebKanalTyp getTyp() {
		return typ;
	}

	/**
	 * @param aTyp the typ
	 */
	public void setTyp(BCnVertriebKanalTyp aTyp) {
		typ = aTyp;
	}

	/**
	 * @return the beschreibung
	 */
	public String getBeschreibung() {
		return beschreibung;
	}

	/**
	 * @param aBeschreibung the beschreibung
	 */
	public void setBeschreibung(String aBeschreibung) {
		beschreibung = aBeschreibung;
	}

	/**
	 * @return the sortierungIndex
	 */
	public Integer getSortierungIndex() {
		return sortierungIndex;
	}

	/**
	 * @param aSortierungIndex the sortierungIndex
	 */
	public void setSortierungIndex(Integer aSortierungIndex) {
		sortierungIndex = aSortierungIndex;
	}
}
