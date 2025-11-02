package com.bcpraha.prj.hdsm.common.to.planer.detail;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.scheduler.BCiEventOTO;

/**
 * <p>
 * Title: {@link BCiPlanerStichtagmessgunWithAusnahmegenehmigungEventOTO}
 * </p>
 * <p>
 * Description: Special type of {@link BCiEventOTO} which is used for Stichtagmessung line in Uebersicht tab to display Stichtagmessung with
 * Ausnahmegenehmigung.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 12.02 16:08:19
 */
@PlTO
public interface BCiPlanerStichtagmessgunWithAusnahmegenehmigungEventOTO extends BCiPlanerStichtagmessungEventOTO, BCiPlanerAusnahmegenehmigungEventOTO {

}
