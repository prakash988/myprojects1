/**
 * Process Response Planning Parameter Mixin
 *
 * @author jaroslav.rulisek
 * @since 11.10.2021
 */
Ext.define('SDBP.component.admin.parameter.ProcessResponsePlanningParameterMixin', {
	//mixinId: 'ProcessResponsePlanningParameterMixin',
	extend: 'Ext.Mixin',

	requires: [
		'BC.utils.TaskUtils',
		'SDBP.i18n'
	],

	uses: [
		'BC.utils.MessageUtils'
	],


	planningParameterDefinitionType: null,

	/** @private
	  @param {Function}  finishCallbackFn */
	finish(finishCallbackFn = null) {
		const v = this.lookupController().getView();


		if (Ext.isFunction(finishCallbackFn)) {
			finishCallbackFn();
		}

		if (v.hasListener('datachanged')) {
			v.fireEvent('datachanged');
		}
	},

	/** @param {SDBP.admin.planning.PlanningParameterOperationResultOTO} response
	 * @param {Function}  finishCallbackFn */

	processResponse: function (response, finishCallbackFn = null) {
		const me = this,
			vm = this.lookupViewModel();

		if (response.success) {

			if (response.dependentDataRecalculationNecessary) {
				BC.utils.TaskUtils.runTaskProcess({
					renderTo: Ext.getBody(),
					requestConfig: {
						params: {
							planningParameterDefinitionType: me.planningParameterDefinitionType,
							planningParameterId: response.planningParameterId
						},
						url: 'admin/planning/readUpdatePlanningParameterDependentDataAsyncProcess.json'
					},
					tContext: vm.get('tContext'),
					refreshType: 'progress',
					finishCallbackFn: function (result, success) {

						if (!success) {
							const warningMessage = SDBP.i18n.text.component.admin.parameter.ProcessResponsePlanningParameterMixin.RECALCULATEDEPENDENTDATAFAILED;
							BC.utils.MessageUtils.showWarning(warningMessage);
						}

						me.finish(finishCallbackFn);
					}
				}, true);


			} else {
				me.finish(finishCallbackFn);
			}

		} else if (response.success === false && !Ext.isEmpty(response.duplicatedPlanningParameterList)) {
			let warningMessage = SDBP.i18n.text.component.admin.parameter.ProcessResponsePlanningParameterMixin.DUPLICATED_PLANNING_PARAMETER_LIST;
			warningMessage += "<br><br>";

			for (let i = 0; i < response.duplicatedPlanningParameterList.length; i++) {
				warningMessage += response.duplicatedPlanningParameterList[i];
			}

			BC.utils.MessageUtils.showWarning(warningMessage);

		}


	}
});