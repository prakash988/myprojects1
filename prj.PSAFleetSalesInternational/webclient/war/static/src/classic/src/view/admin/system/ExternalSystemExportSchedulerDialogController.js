/**
 * External System Export Scheduler Dialog - Controller
 *
 * @author petr.darbujan
 * @since 23.02.2021
 */
Ext.define('PSAFS.view.admin.system.ExternalSystemExportSchedulerDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsExternalSystemExportSchedulerDialogController',

	requires: [
		'BC.utils.CommonUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.extsys.ExternalSystemExportSchedulerITOModel'
	],

	uses: [
		'BC.EnumMetadata',
		'BC.utils.MessageUtils',
		'BC.utils.TaskUtils'
	],

	/**
	 * @param {Ext.Component} component
	 */
	onDialogRender: function (component) {
		this.onRefresh()
	},

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'extsys/readExternalSystemExportScheduler.json',
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type{PSAFS.extsys.ExternalSystemExportSchedulerOTO} data */
				const data = result.data;
				if (result.success && data) {

					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('schedulerData', data);
						vm.getStore('mandantStore').loadRawData(data.mandantList);
						v.getForm().validate();
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onOK: function (component, e) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		if (!v.getForm().isValid()) {
			return;
		}

		const schedulerData = vm.get('schedulerData'),
			params = BC.utils.RecordUtils.getByTOMetadata(schedulerData, PSAFS.modelGen.extsys.ExternalSystemExportSchedulerITOModel.metadata),
			processTitle = PSAFS.i18n.text.admin.system.dialog.externalSystemExportScheduler.PROCESS_TITLE;

		params.mandantList = BC.utils.RecordUtils.idsOf(params.mandantList);

		// if (Ext.isEmpty(params.mandantList)) {
		// 	BC.utils.MessageUtils.showMsgBox({
		// 		type: BC.utils.MessageUtils.types.WARNING,
		// 		msg: PSAFS.i18n.text.admin.system.dialog.externalSystemExportScheduler.validation.MANDANT_IS_MANDATORY
		// 	});
		// 	return;
		// }

		Ext.MessageBox.confirm(processTitle, PSAFS.i18n.text.admin.msg.EXPORTCONFIRMTEXT, function (btn) {
			if (btn === 'yes') {
				BC.utils.TaskUtils.runAsyncTaskProcess({
					statusInterval: 2000,
					processTitle: processTitle,
					refreshType: 'progress',
					requestConfig: {
						url: 'extsys/readScheduleExternalSystemDataExportAsyncProcess.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
					},
					finishCallbackFn: function (result, success) {
						if (success) {
							BC.utils.MessageUtils.showMsgBox({
								type: BC.utils.MessageUtils.types.INFO,
								msg: PSAFS.i18n.text.admin.system.dialog.externalSystemExportScheduler.PROCESS_DONE_MSG
							});
						}
					}
				});
			}
		});

	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onCancel: function (component, e) {
		this.getView().destroy();
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model} record
	 */
	onExportTypeSelect: function (combo, record) {
		const vm = this.getViewModel();

		if (record && (combo.hasFocus || (combo.picker && combo.picker.hasFocus))) {
			if (vm.get('schedulerData.marketFieldPermissionLevel') === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
				vm.set('schedulerData.market', null);
			}
			//this.getStore('mandantStore').removeAll();
			vm.set('schedulerData.mandantList', null);
			const exportType = BC.utils.RecordUtils.idOf(record);
			if (PSAFS.EnumMetadata.extsys.ExternalSystemExportType.constants.IFDB.name !== exportType) {
				vm.set('schedulerData.exportFullCustomerHierarchy', false);
				vm.set('schedulerData.includeHistoricCustomerRelations', false);
			}
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model/Ext.data.Model[]} record
	 */
	onMarketSelect: function (combo, record) {
		if (record && (combo.hasFocus || (combo.picker && combo.picker.hasFocus))) {
			this.getStore('mandantStore').removeAll();
		}
	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onCustomerHierarchyOptionChange: function (component, newValue, oldValue) {
		const vm = this.getViewModel();
		if (component.hasFocus) {
			if (newValue) {
				//vm.getStore('mandantStore').removeAll();
				vm.set('schedulerData.mandantList', null);
			} else {
				vm.set('schedulerData.includeHistoricCustomerRelations', false);
			}
		}
	}

});
