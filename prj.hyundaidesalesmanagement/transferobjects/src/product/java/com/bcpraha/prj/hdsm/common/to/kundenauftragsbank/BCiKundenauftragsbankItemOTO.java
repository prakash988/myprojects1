package com.bcpraha.prj.hdsm.common.to.kundenauftragsbank;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankNodeTyp;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnModellSetWerk;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastWertNodeTyp;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiForecastItemOTO;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankItemOTO}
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
 * @date 27.10.2022 8:49
 */
@PlTO
public interface BCiKundenauftragsbankItemOTO extends BCiKundenauftragsbankItemTO,BCiOutputDataObject {

}
