package com.bcpraha.prj.hdsm.common.to.common;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCommonString4ComboITO}
 * </p>
 * <p>
 * Description: Transfer object is used for transfer of basic string to combobox. Comboboxes are not
 * able to process list of Strings (e.g. Kundenkategorie combobox in Vorgang base data grid) so we
 * always send a list of this objects.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author martin.krcmar
 * @date 27.6.2011 15:40:56
 * @version $Rev: 4521 $
 */
@BlTO
@PlTO
public interface BCiCommonString4ComboITO extends BCiInputDataObject, BCiCommonString4ComboTO {}
