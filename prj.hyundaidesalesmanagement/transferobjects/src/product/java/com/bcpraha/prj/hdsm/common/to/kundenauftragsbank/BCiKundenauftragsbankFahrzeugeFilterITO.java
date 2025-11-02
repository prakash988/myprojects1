package com.bcpraha.prj.hdsm.common.to.kundenauftragsbank;

import java.util.Date;

import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankColumnTyp;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankNodeTyp;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnModellSetWerk;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankFahrzeugeFilterITO}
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
 * @date 25.11.2022 11:35
 */

@PlTO
public interface BCiKundenauftragsbankFahrzeugeFilterITO extends BCiInputDataObject {

	Date getStatusDatum();

	BCnKundenauftragsbankNodeTyp getNodeTyp();

	Long getIdHaendler();

	Long getIdRegion();

	Long getIdDistrikt();

	Long getIdModellSet();

	BCnModellSetWerk getModellSetWerk();

	BCnKundenauftragsbankColumnTyp getColumnTyp();

}
