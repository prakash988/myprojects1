package com.bcpraha.prj.hdsm.dal.eo.kundenauftragsbank;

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

import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankColumnTyp;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankNodeTyp;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnModellSetWerk;
import com.bcpraha.prj.hdsm.dal.common.kundenauftragsbank.BCcKundenauftragsbankColumnTypEnumUserType;
import com.bcpraha.prj.hdsm.dal.common.kundenauftragsbank.BCcModellSetWerkEnumUserType;
import com.bcpraha.prj.hdsm.dal.common.planer.BCcStichtagPeriodeErgebnisBestellungWertungTypEnumUserType;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRegionEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.meinefzg.BCcVBdMeineFahrzeugeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVBdKundenauftragsbankFahrzeugEO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 25.11.2022 10:52
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.ENTITY_NAME)
public class BCcVBdKundenauftragsbankFahrzeugEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.ID_BESTELLUNG__NAME, unique = true)
	private Long idBestellung;

	@Type(type = BCcKundenauftragsbankColumnTypEnumUserType.PATH)
	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.COLUMN_TYPE__NAME)
	private BCnKundenauftragsbankColumnTyp columnType;

	@Type(type = BCcModellSetWerkEnumUserType.PATH)
	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.MODELL_SET_WERK__NAME)
	private BCnModellSetWerk modellSetWerk;

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.ID_REGION__NAME)
	private Long idRegion;

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.ID_DISTRIKT__NAME)
	private Long idDistrikt;

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.ID_MODELL_SET__NAME)
	private Long idModellSet;

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;


	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.DISTRIKT_CODE__NAME)
	private String distriktCode;

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.HAUPT_HAENDLER_NUMMER__NAME)
	private String hauptHaendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.FGN__NAME)
	private String fgn;

	public String getFgn() {
		return fgn;
	}

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.HAENDLER_NUMMER__NAME)
	private String haendlerNummer;

	public String getHaendlerNummer() {
		return haendlerNummer;
	}


	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.HAENDLER_NAME__NAME)
	private String haendlerName;

	public String getHaendlerName() {
		return haendlerName;
	}

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.BESTELLUNG_NUMMER__NAME)
	private String bestellungNummer;

	public String getBestellungNummer() {
		return bestellungNummer;
	}

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.FSC_CODE__NAME)
	private String fscCode;

	public String getFscCode() {
		return fscCode;
	}


	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.MODELL_NAME__NAME)
	private String modellName;


	public String getModellName() {
		return modellName;
	}

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.MODELL_BEZEICHNUNG__NAME)
	private String modellBezeichnung;

	public String getModellBezeichnung() {
		return modellBezeichnung;
	}

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.FARBE_NAME_AUSSEN__NAME)
	private String farbeNameAussen;

	public String getFarbeNameAussen() {
		return farbeNameAussen;
	}


	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.ENDKUNDE_NAME__NAME)
	private String endeKundeName;

	public String getEndeKundeName() {
		return endeKundeName;
	}

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.KUNDENVERTRAG_DATUM__NAME)
	private Date kundenvertragDatum;

	public Date getKundenvertragDatum() {
		return kundenvertragDatum;
	}

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.KUNDENVERTRAG_ART__NAME)
	private String kundenvertragArt;

	public String getKundenvertragArt() {
		return kundenvertragArt;
	}

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.HAENDLER_NUMMER_ALS_ZULASSUNG__NAME)
	private String haendlerNummerAklZulassung;

	public String getHaendlerNummerAklZulassung() {
		return haendlerNummerAklZulassung;
	}

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.PLAN_ZULASSUNG_DATUM__NAME)
	private Date planZulassungDatum;

	public Date getPlanZulassungDatum() {
		return planZulassungDatum;
	}

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.STATUS__NAME)
	private String status;

	public String getStatus() {
		return status;
	}

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.VERKAUFSTYP_NAME__NAME)
	private String verkaufstypName;

	public String getVerkaufstypName() {
		return verkaufstypName;
	}

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.FAKTURA_DATUM__NAME)
	private Date fakturaDatum;

	public Date getFakturaDatum() {
		return fakturaDatum;
	}

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.ANKUNFT_HAENDLER_DATUM__NAME)
	private Date ankunftHaendlerDatum;

	public Date getAnkunftHaendlerDatum() {
		return ankunftHaendlerDatum;
	}


	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.STANDTAGE_SEIT_FAKTURA__NAME)
	private Integer standTageSeitFaktura;

	public Integer getStandTageSeitFaktura() {
		return standTageSeitFaktura;
	}

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.STATUS_DATUM__NAME)
	private Date statusDatum;

	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.ZULASSUNG_DATUM__NAME)
	private Date zulassungDatum;


	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.ZULASSUNG_ERFASST_AM__NAME)
	private Date zulassungErfasstAm;


	@Column(name = BCcgDbMetadata.V_BD_KUNDENAUFTRAGSBANK_FAHRZEUG_ENTITY.STANDTAGE_SEIT_LIEFERUNG__NAME)
	private Integer standtageSeitLieferung;


	/**
	 * Constructs {@link BCcVBdMeineFahrzeugeEO}
	 */

	public BCcVBdKundenauftragsbankFahrzeugEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getIdBestellung();
	}

	/**
	 * @return statusDatum
	 */

	public Date getStatusDatum() {
		return statusDatum;
	}

	/**
	 * @return zulassungDatum
	 */

	public Date getZulassungDatum() {
		return zulassungDatum;
	}

	/**
	 * @return zulassungErfasstAm
	 */

	public Date getZulassungErfasstAm() {
		return zulassungErfasstAm;
	}

	/**
 	 * @return standtageSeitLieferung
	 */
	public Integer getStandtageSeitLieferung() {
		return standtageSeitLieferung;
	}

	/**
	 * @return the idBestellungName
	 */
	public Long getIdBestellung() {
		return idBestellung;
	}

	/**
	 * @return the regionName
	 */
	public Long getIdRegion() {
		return idRegion;
	}

	/**
	 * @return the distriktCode
	 */
	public String getDistriktCode() {
		return distriktCode;
	}

	/**
	 * @return the idHaendler
	 */
	public Long getIdHaendler() {
		return idHaendler;
	}

	/**
	 * @return the hauptHaendlerNummer
	 */
	public String getHauptHaendlerNummer() {
		return hauptHaendlerNummer;
	}

	/**
	 * @return the idDistrikt
	 */
	public Long getIdDistrikt() {
		return idDistrikt;
	}

	public Long getIdModellSet() {
		return idModellSet;
	}

	public BCnKundenauftragsbankColumnTyp getColumnType() {
		return columnType;
	}

	public BCnModellSetWerk getModellSetWerk() {
		return modellSetWerk;
	}
}

