package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.DisableValidation;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiNewAnfrageStatusInfoITO}
 * </p>
 * <p>
 * Description: NewAnfrageStatusInfoITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 07-07-2023 12:30
 */

@PlTO
@DisableValidation
public interface BCiNewAnfrageStatusInfoITO extends BCiInputDataObject, BCiAnfrageStatusInfoITO {
}
