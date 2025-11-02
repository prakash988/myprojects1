package com.bcpraha.prj.hdsm.dal.eo.bluelinkaktivierungsrate;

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
 * Title: {@link BCcBluelinkAktivierungsrateFahrzeugEO}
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
@Table(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ENTITY_NAME)
public class BCcBluelinkAktivierungsrateFahrzeugEO extends BCcCommonPersistentEO implements Serializable {

	private static final long serialVersionUID = -2367971879057620797L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_BLUELINK_FAHRZEUG__NAME, unique = true)
	private Long idBluelinkFahrzeug;
	@Nullable(value = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_REGION__NULLABLE)

	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_REGION__NAME)
	private Long idRegion;
	@Nullable(value = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_DISTRIKT__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_DISTRIKT__NAME)
	private Long idDistrikt;

	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.DISTRIKT_CODE__NAME)
	@Nullable(value = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.DISTRIKT_CODE__NULLABLE)
	private String distriktCode;
	@Nullable(value = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_MODELL_SET__NULLABLE)

	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_MODELL_SET__NAME)
	private Long idModellSet;
	@Nullable(value = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_HAUPT_HAENDLER__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_HAUPT_HAENDLER__NAME)
	private Long idHauptHaendler;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_HAENDLER__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_HAENDLER__NULLABLE)
	private BCcHaendlerEO haendler;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_DISTRIKT__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_DISTRIKT__NULLABLE)
	private BCcDistriktEO distrikt;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_REGION__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_REGION__NULLABLE)
	private BCcRegionEO region;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_MODELL_SET__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ID_MODELL_SET__NULLABLE)
	private BCcModellSetEO modellSet;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.REGION_NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.REGION_NAME__LENGTH)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.REGION_NAME__NAME)
	private String regionName;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.HAUPT_HAENDLER_NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.HAUPT_HAENDLER_NAME__LENGTH)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.HAUPT_HAENDLER_NAME__NAME)
	private String hauptHaendlerName;

	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.HAUPT_HAENDLER_NUMMER__NULLABLE)
	@Size(max = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.HAUPT_HAENDLER_NUMMER__LENGTH)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.HAUPT_HAENDLER_NUMMER__NAME)
	private String hauptHaendlerNummer;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.HAENDLER_NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.HAENDLER_NAME__LENGTH)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.HAENDLER_NAME__NAME)
	private String haendlerName;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.HAENDLER_NUMMER__NULLABLE)
	@Size(max = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.HAENDLER_NUMMER__LENGTH)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.HAENDLER_NUMMER__NAME)
	private String haendlerNummer;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.MODELL_NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.MODELL_NAME__LENGTH)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.MODELL_NAME__NAME)
	private String modellName;
	//info about the bluelink activation: Stuf 1 (Aktivierungen im Fahrzeug) and Stuf 2 (Aktivirungen in der App)
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.IST_STUFE1_ZULASSUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.IST_STUFE1_ZULASSUNG__NAME)
	private Boolean stuf1Zullassung;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.IST_STUFE1_AKTIVIERUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.IST_STUFE1_AKTIVIERUNG__NAME)
	private Boolean stuf1Aktivierung;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.IST_STUFE2_ZULASSUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.IST_STUFE2_ZULASSUNG__NAME)
	private Boolean stuf2Zullassung;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.IST_STUFE2_AKTIVIERUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.IST_STUFE2_AKTIVIERUNG__NAME)
	private Boolean stuf2Aktivierung;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.IST_STUFE2_NICHT_AKTIVIERUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.IST_STUFE2_NICHT_AKTIVIERUNG__NAME)
	private Boolean stuf2NichtAktivierung;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.IST_HDLZUL_KFZ_NICHTAKTIV__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.IST_HDLZUL_KFZ_NICHTAKTIV__NAME)
	private Boolean istHdlzulKfzNichtAktiv;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.IST_KUNZUL_KFZ_NICHTAKTIV__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.IST_KUNZUL_KFZ_NICHTAKTIV__NAME)
	private Boolean istKunzulKfzNichtAktiv;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.IST_KUNZUL_APP_NICHTAKTIV__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.IST_KUNZUL_APP_NICHTAKTIV__NAME)
	private Boolean istKunzulAppNichtAktiv;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.FGN__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.FGN__NAME)
	private String fgn;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.BLUELINK_STATUS__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.BLUELINK_STATUS__NAME)
	private String bluelinkStatus;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ENDKUNDE_ZULASSUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ENDKUNDE_ZULASSUNG_DATUM__NAME)
	private Date endkundeZulassungDatum;
	//todo: (zulassungErfasstAmOderEndkundenDatum) is deprecated, remove later
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ZULAS_ERFAST_OR_ENDKUN_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ZULAS_ERFAST_OR_ENDKUN_DATUM__NAME)
	private Date zulassungErfasstAmOderEndkundenDatum;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.STATUS_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.STATUS_DATUM__NAME)
	private Date statusDatum;

	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.LIEFERDATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.LIEFERDATUM__NAME)
	private Date lieferDatum;

	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.VERKAUFSTYP_CODE__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.VERKAUFSTYP_CODE__NAME)
	private String verkaufstypCode;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.VERKAUFSTYP_NAME__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.VERKAUFSTYP_NAME__NAME)
	private String verkaufstypName;

	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ZULASSUNG_ERFASSUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ZULASSUNG_ERFASSUNG_DATUM__NAME)
	private Date zulassungErfassungDatum;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ENDKUNDE_VERKAUFSTYP_CODE__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ENDKUNDE_VERKAUFSTYP_CODE__NAME)
	private String endkundeVerkaufstypCode;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ENDKUNDE_VERKAUFSTYP_NAME__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ENDKUNDE_VERKAUFSTYP_NAME__NAME)
	private String endkundeVerkaufstypName;
	@Nullable(BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.BLUELINK_FAHRZEUG_ENTITY.ENDKUNDE_ZULASSUNG_ERFASSUNG_DATUM__NAME)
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
	 * @return the statusDatum
	 */
	public Date getStatusDatum() {
		return statusDatum;
	}

	/**
	 * @return the lieferDatum
	 */
	public Date getLieferDatum() {
		return lieferDatum;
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
	 * @return the zulassungErfassungDatum
	 */
	public Date getZulassungErfassungDatum() {
		return zulassungErfassungDatum;
	}

	/**
	 * @return the endkundeZulassungDatum
	 */
	public Date getEndkundeZulassungDatum() {
		return endkundeZulassungDatum;
	}

	/**
	 * @return the bluelinkStatus
	 */
	public String getBluelinkStatus() {
		return bluelinkStatus;
	}

	/**
	 * @return the verkaufstypCode
	 */
	public String getVerkaufstypCode() {
		return verkaufstypCode;
	}

	/**
	 * @return the idBluelinkFahrzeug
	 */
	public Long getIdBluelinkFahrzeug() {
		return idBluelinkFahrzeug;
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
	 * @return the stuf1Zullassung
	 */
	public Boolean getStuf1Zullassung() {
		return stuf1Zullassung;
	}

	/**
	 * @return the stuf1Aktivierung
	 */
	public Boolean getStuf1Aktivierung() {
		return stuf1Aktivierung;
	}

	/**
	 * @return the stuf2Zullassung
	 */
	public Boolean getStuf2Zullassung() {
		return stuf2Zullassung;
	}

	/**
	 * @return the stuf2Aktivierung
	 */
	public Boolean getStuf2Aktivierung() {
		return stuf2Aktivierung;
	}

	/**
	 * @return the fgn (Fahrgestellnummer)
	 */
	public String getFgn() {
		return fgn;
	}

	@Override
	protected Object getBusinessKey() {
		return this.getIdBluelinkFahrzeug();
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

	/**
	 * @return the istHdlzulKfzNichtAktiv
	 */
	public Boolean getIstHdlzulKfzNichtAktiv() {
		return istHdlzulKfzNichtAktiv;
	}

	/**
	 * @return the istKunzulKfzNichtAktiv
	 */
	public Boolean getIstKunzulKfzNichtAktiv() {
		return istKunzulKfzNichtAktiv;
	}

	/**
	 * @return the istKunzulAppNichtAktiv
	 */
	public Boolean getIstKunzulAppNichtAktiv() {
		return istKunzulAppNichtAktiv;
	}

	/**
	 * @return the zulassungErfasstAmOderEndkundenDatum
	 */
	public Date getZulassungErfasstAmOderEndkundenDatum() {
		return zulassungErfasstAmOderEndkundenDatum;
	}

	/**
	 * @return the stuf2NichtAktivierung
	 */
	public Boolean getStuf2NichtAktivierung() {
		return stuf2NichtAktivierung;
	}

	/**
	 * @return the verkaufstypName
	 */
	public String getVerkaufstypName() {
		return verkaufstypName;
	}
}
