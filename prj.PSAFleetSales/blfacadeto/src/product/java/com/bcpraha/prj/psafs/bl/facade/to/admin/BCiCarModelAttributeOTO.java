package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCarModelAttributeOTO}
 * </p>
 * <p>
 * Description: Car model attribute
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.07.2018 14:50
 */
@PlTO
public interface BCiCarModelAttributeOTO extends BCiCommonCarModelAttributeOTO<BCiKeyValueOTO<String, String>> {

}
