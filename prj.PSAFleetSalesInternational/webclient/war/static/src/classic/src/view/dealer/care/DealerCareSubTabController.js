/**
 * DealerCare SubTabController
 *
 * @author Sreeraj Rajappan
 * @since 07-12-2017
 */
Ext.define('PSAFS.view.dealer.care.DealerCareSubTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsDealerCareSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.dealer.DealerCareDataOTOModel'
	],

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			params = {
				dealerId: vm.get('dealerId'),
				mandantContext: vm.get('mandantContext')
			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'dealer/readDealerCareData.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.dealer.DealerCareDataOTO} data
				 */
				const data = result.data;
				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('dealerCareData', data);
						vm.set('changeTimestamp', data.changeTimestamp);
						vm.notify();
						v.refreshMode();
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onEdit: function () {
		this.getStore('salesAreaListStore').reload();
		this.getViewModel().set('dealerCareSlaveTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onSave: function () {
		const v = this.getView();

		if (!v.child('form').isValid()) {
			return;
		}

		const vm = this.getViewModel(),
			/** @type {PSAFS.dealer.ChangedDealerCareDataITO} params */
			params = {
				changeTimestamp: vm.get('changeTimestamp'),
				dealerId: vm.get('dealerId'),
				isScoringToolSupported: vm.get('dealerCareData.' + PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.isScoringToolSupported.name),
				preferredSalesAreaId: BC.utils.RecordUtils.idOf(vm.get('dealerCareData.' + PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.preferredSalesArea.name))
			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'dealer/updateDealerCareData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {

				if (result.success) {
					vm.set('dealerCareSlaveTabMode', BC.utils.BehaviorUtils.modes.view);

					if (v.hasListener('datachanged')) {
						v.fireEvent('datachanged');
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onEditCancel: function () {
		const me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.doEditCancel();
				}
			});
	},

	doEditCancel: function () {
		this.getViewModel().set('dealerCareSlaveTabMode', BC.utils.BehaviorUtils.modes.view);
		this.onRefresh();
	},

	keyValueRenderer: function (val) {
		return Ext.isObject(val) ? val.text : val;
	},

	onPreferredSalesAreaChange: function (c, newVal) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			preferredSalesAreaCombo = v.lookupReference('preferredSalesAreaCombo'),
			val = Ext.isObject(newVal) ? newVal.id : newVal;

		if (val === PSAFS.EnumMetadata.system.SalesAreaAssigmentType.constants.DEFAULT.name) {

			/**
			 * @type{PSAFS.dealer.DealerCareDataOTO} dealerCareData
			 */
			const dealerCareData = vm.get('dealerCareData');
			this.updateResponsibleUserName(dealerCareData.salesArea);

			vm.set('preferredSalesAreaComboMB', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
			preferredSalesAreaCombo.allowBlank = true;
			preferredSalesAreaCombo.setValue(null);
			preferredSalesAreaCombo.reset();
		} else {
			vm.set('preferredSalesAreaComboMB', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			preferredSalesAreaCombo.allowBlank = false;
			preferredSalesAreaCombo.validate();
		}

		vm.notify();
	},

	/**
	 *
	 * @param c
	 * @param {Ext.data.Model} record
	 */
	onPreferredSalesAreaSelect: function (c, record) {
		this.updateResponsibleUserName(record ? record.data : record);
	},

	/**
	 *
	 * @param {PSAFS.system.SalesAreaAssigmentOTO} assigmentData  data
	 */
	updateResponsibleUserName: function (assigmentData) {
		const responsibleUserName = assigmentData ? assigmentData.responsibleUserName : null;

		this.getViewModel().set('dealerCareData.' + PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.responsibleZoneManagerUserName.name, responsibleUserName);
	},

	/**
	 * @param {Ext.form.field.Field} field
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onScoringToolSupportedChange: function (field, newValue, oldValue) {
		const vm = this.getViewModel();

		if (field.hasFocus) {
			vm.set('dealerCareData.' + PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.isScoringToolSupported.name, newValue);
		}
	}
});