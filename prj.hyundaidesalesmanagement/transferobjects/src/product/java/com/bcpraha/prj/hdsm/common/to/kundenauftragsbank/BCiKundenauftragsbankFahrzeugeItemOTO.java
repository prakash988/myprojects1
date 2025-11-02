package com.bcpraha.prj.hdsm.common.to.kundenauftragsbank;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankFahrzeugeItemOTO}
 * </p>
 * <p>
 * Description: OTO for kundenauftragsbank fahrzeuge export data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 12.12.2022 13:14
 */
@PlTO
public interface BCiKundenauftragsbankFahrzeugeItemOTO extends BCiOutputDataObject {
    String getColumnType();

    String getColumnName();

    String getHauptHaendlerNummer();

    String getDistrictCode();

    String getFGN();

    String getHaendlerNummer();

    String getHaendlerName();

    String getBestellungNummer();

    String getFSCCode();

    String getModellName();

    String getModellBezeichnung();

    String getFarbeNameAussen();

    String getEndkundeName();

    Date getKundenvertragdatum();

    String getKundenvertragArt();

    String getHaendlerNummerAlsZulassung();

    Date getPlanZulassungdatum();

    String getStatus();

    String getVerkaufstypName();

    Date getFakturaDatum();

    Date getAnkunftHaendlerDatum();

    Integer getStandtageSeitFaktura();

    Date getStatusDatum();

    String getModelSetWork();

    String getRegionName();

    Date getZulassungDatum();

    Date getZulassungErfasstAm();

    Integer getStandtageSeitLieferung();
}
