package com.bcpraha.prj.hdsm.dal.eo.penetrationsRate;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcPenetrationFahrzeugEO}
 * </p>
 * <p>
 * Description: Bluelink Aktivierungsrate entity
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 28.06.2023
 */
@Entity
@Table(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ENTITY_NAME)
public class BCcPenetrationFahrzeugEO extends BCcCommonPersistentEO implements Serializable {

	private static final long serialVersionUID = 6918003991671579221L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_PENETRATION_FAHRZEUG__NAME, unique = true)
	private Long idPenetrationsRateFahrzeug;
	@Nullable(value = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_REGION__NULLABLE)

	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_REGION__NAME)
	private Long idRegion;
	@Nullable(value = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_DISTRIKT__NULLABLE)
	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_DISTRIKT__NAME)
	private Long idDistrikt;

	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.DISTRIKT_CODE__NAME)
	@Nullable(value = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.DISTRIKT_CODE__NULLABLE)
	private String distriktCode;
	@Nullable(value = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_MODELL_SET__NULLABLE)

	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_MODELL_SET__NAME)
	private Long idModellSet;
	@Nullable(value = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_HAUPT_HAENDLER__NULLABLE)
	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_HAUPT_HAENDLER__NAME)
	private Long idHauptHaendler;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_HAENDLER__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_HAENDLER__NULLABLE)
	private BCcHaendlerEO haendler;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_DISTRIKT__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_DISTRIKT__NULLABLE)
	private BCcDistriktEO distrikt;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_REGION__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_REGION__NULLABLE)
	private BCcRegionEO region;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_MODELL_SET__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ID_MODELL_SET__NULLABLE)
	private BCcModellSetEO modellSet;
	@Nullable(BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.REGION_NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.REGION_NAME__LENGTH)
	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.REGION_NAME__NAME)
	private String regionName;
	@Nullable(BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.HAUPT_HAENDLER_NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.HAUPT_HAENDLER_NAME__LENGTH)
	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.HAUPT_HAENDLER_NAME__NAME)
	private String hauptHaendlerName;

	@Nullable(BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.HAUPT_HAENDLER_NUMMER__NULLABLE)
	@Size(max = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.HAUPT_HAENDLER_NUMMER__LENGTH)
	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.HAUPT_HAENDLER_NUMMER__NAME)
	private String hauptHaendlerNummer;
	@Nullable(BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.HAENDLER_NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.HAENDLER_NAME__LENGTH)
	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.HAENDLER_NAME__NAME)
	private String haendlerName;
	@Nullable(BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.HAENDLER_NUMMER__NULLABLE)
	@Size(max = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.HAENDLER_NUMMER__LENGTH)
	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.HAENDLER_NUMMER__NAME)
	private String haendlerNummer;
	@Nullable(BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.MODELL_NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.MODELL_NAME__LENGTH)
	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.MODELL_NAME__NAME)
	private String modellName;


	@Nullable(BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.FGN__NULLABLE)
	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.FGN__NAME)
	private String fgn;

	@Nullable(BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ENDKUNDE_ZULASSUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ENDKUNDE_ZULASSUNG_DATUM__NAME)
	private Date endkundeZulassungDatum;

	@Nullable(BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.STATUS_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.STATUS_DATUM__NAME)
	private Date statusDatum;

	@Nullable(BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.BANKNAME__NULLABLE)
	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.BANKNAME__NAME)
	private String bankName;

	@Nullable(BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ENDKUNDE_VERKAUFSTYP_CODE__NULLABLE)
	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ENDKUNDE_VERKAUFSTYP_CODE__NAME)
	private String endkundeVerkaufstypCode;
	@Nullable(BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ENDKUNDE_VERKAUFSTYP_NAME__NULLABLE)
	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ENDKUNDE_VERKAUFSTYP_NAME__NAME)
	private String endkundeVerkaufstypName;
	@Nullable(BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.PENETRATION_FAHRZEUG_ENTITY.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM__NAME)
	private Date endkundenVerkaufserfassDatum;

	/**
	 * @return the endkundeVerkaufstypCode
	 */
	public String getEndkundeVerkaufstypCode() {
		return endkundeVerkaufstypCode;
	}

	/**
	 * @return the endkundeVerkaufstypName
	 */
	public String getEndkundeVerkaufstypName() {
		return endkundeVerkaufstypName;
	}

	/**
	 * @return the endkundenVerkaufserfassDatum
	 */
	public Date getEndkundenVerkaufserfassDatum() {
		return endkundenVerkaufserfassDatum;
	}

	/**
	 * @return the bankName
	 */
	public String getBankName() {
		return bankName;
	}

	/**
	 * @return the statusDatum
	 */
	public Date getStatusDatum() {
		return statusDatum;
	}


	/**
	 * @return the idRegion
	 */
	public Long getIdRegion() {
		return idRegion;
	}

	/**
	 * @return the idDistrikt
	 */
	public Long getIdDistrikt() {
		return idDistrikt;
	}

	/**
	 * @return the idModellSet
	 */
	public Long getIdModellSet() {
		return idModellSet;
	}

	/**
	 * @return the idHaendler
	 */
	public Long getIdHauptHaendler() {
		return idHauptHaendler;
	}


	/**
	 * @return the endkundeZulassungDatum
	 */
	public Date getEndkundeZulassungDatum() {
		return endkundeZulassungDatum;
	}

	/**
	 * @return the idBluelinkFahrzeug
	 */
	public Long getIdPenetrationsRateFahrzeug() {
		return idPenetrationsRateFahrzeug;
	}

	/**
	 * @return the haendler
	 */
	public BCcHaendlerEO getHaendler() {
		return haendler;
	}

	/**
	 * @return the distrikt
	 */
	public BCcDistriktEO getDistrikt() {
		return distrikt;
	}

	/**
	 * @return the region
	 */
	public BCcRegionEO getRegion() {
		return region;
	}

	/**
	 * @return the modellSet
	 */
	public BCcModellSetEO getModellSet() {
		return modellSet;
	}

	/**
	 * @return the regionName
	 */
	public String getRegionName() {
		return regionName;
	}

	/**
	 * @return the hauptHaendlerName
	 */
	public String getHauptHaendlerName() {
		return hauptHaendlerName;
	}

	/**
	 * @return the haendlerName
	 */
	public String getHaendlerName() {
		return haendlerName;
	}

	/**
	 * @return the modellName
	 */
	public String getModellName() {
		return modellName;
	}

	/**
	 * @return the fgn (Fahrgestellnummer)
	 */
	public String getFgn() {
		return fgn;
	}

	@Override
	protected Object getBusinessKey() {
		return this.getIdPenetrationsRateFahrzeug();
	}

	/**
	 * @return the distriktCode
	 */
	public String getDistriktCode() {
		return distriktCode;
	}

	/**
	 * @return the hauptHaendlerNummer
	 */
	public String getHauptHaendlerNummer() {
		return hauptHaendlerNummer;
	}

	/**
	 * @return the haendlerNummer
	 */
	public String getHaendlerNummer() {
		return haendlerNummer;
	}

}
