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
		'BC.utils.ResourceUtils',
		'PSAFS.modelGen.dealer.DealerCareDataOTOModel'
	],

	onRefresh: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			params = {
				dealerId: vm.get('dealerId'),
				mandantContext: vm.get('mandantContext')
			};

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'dealer/readDealerCareData.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.dealer.DealerCareDataOTO} data
				 */
				var data = result.data;
				if (result.success && data) {

					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('dealerCareData', data);
						vm.set('responsibleSalesAreaKamUserName', data.responsibleSalesAreaKamUserName);
						vm.set('changeTimestamp', data.changeTimestamp);
						vm.notify();
						v.refreshMode();
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onEdit: function () {
		this.getViewModel().set('dealerCareSlaveTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onSave: function () {
		if (!this.getView().child('form').isValid()) {
			return;
		}

		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.dealer.ChangedDealerCareDataITO} params
			 */
			params = {},
			preferredKamSalesArea = vm.get('dealerCareData.' + PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.preferredKamSalesArea.name),
			preferredKamSalesAreaId = Ext.isObject(preferredKamSalesArea) ? preferredKamSalesArea.id : preferredKamSalesArea,
			preferredSalesArea = vm.get('dealerCareData.' + PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.preferredSalesArea.name),
			preferredSalesAreaId = Ext.isObject(preferredSalesArea) ? preferredSalesArea.id : preferredSalesArea;

		v.setLoading();

		params.changeTimestamp = vm.get('changeTimestamp');
		params.dealerId = vm.get('dealerId');
		params.preferredKamSalesAreaId = preferredKamSalesAreaId;
		params.preferredSalesAreaId = preferredSalesAreaId;
		params.mandantContext = vm.get('mandantContext');

		BC.utils.RequestUtils
			.ajax({
				url: 'dealer/updateDealerCareData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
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
		var me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.doEditCancel();
				}
			});
	},

	doEditCancel: function () {
		var vm = this.getViewModel();

		vm.set('dealerCareSlaveTabMode', BC.utils.BehaviorUtils.modes.view);
		vm.notify();
		this.onRefresh();
	},

	onGenerateKAMSalesReport: function () {
		var vm = this.getViewModel();

		BC.utils.ResourceUtils.generateAndDownloadDocument({
			tContext: vm.get('tContext'),
			context: { mandantContext: vm.get('mandantContext') },
			requestConfig: {
				url: 'system/generateKamSalesAreaReport.json'
			}
		}, true);
	},

	onKamSalesAreaChange: function (c, newVal) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			preferredKamSalesAreaCombo = v.lookupReference('preferredKamSalesAreaCombo'),
			val = Ext.isObject(newVal) ? newVal.id : newVal;

		if (val === PSAFS.EnumMetadata.system.SalesAreaType.constants.DEFAULT.name) {
			/**
			 * @type{PSAFS.dealer.DealerCareDataOTO} dealerCareData
			 */
			var dealerCareData = vm.get('dealerCareData');
			var salesAreaId = Ext.isObject(dealerCareData.kamSalesArea) ? dealerCareData.kamSalesArea.id : null;

			vm.set('preferredKamSalesAreaComboMB', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
			preferredKamSalesAreaCombo.allowBlank = true;
			vm.set('dealerCareData.' + PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.responsibleSalesAreaKamUserName.name, vm.get('responsibleSalesAreaKamUserName'));
			preferredKamSalesAreaCombo.setValue(null);
			preferredKamSalesAreaCombo.reset();
			me.readResponsibleUserForSalesArea(salesAreaId, true);
		}
		else {
			vm.set('preferredKamSalesAreaComboMB', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			preferredKamSalesAreaCombo.allowBlank = false;
			preferredKamSalesAreaCombo.validate();
		}

		vm.notify();
	},

	onPreferredKamSalesAreaSelect: function (c, record) {
		var me = this,
			salesAreaId = record.getId();

		me.readResponsibleUserForSalesArea(salesAreaId, true);
	},

	/**
	 * @param salesAreaId
	 * @param {Boolean} isKam
	 */
	readResponsibleUserForSalesArea: function (salesAreaId, isKam) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {};

		if (Ext.isEmpty(salesAreaId)) {
			vm.set('responsibleSalesAreaKamUserName', null);
			return;
		}

		v.setLoading();
		params.salesAreaId = salesAreaId;
		params.includeSalesAreaResponsibleKamUsers = isKam;
		params.includeSalesAreaResponsibleB2bUsers = !isKam;
		params.mandantContext = vm.get('mandantContext');

		BC.utils.RequestUtils
			.ajax({
				url: 'system/readResponsibleUsersForSalesArea.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.system.SalesAreaOTO} data
				 */
				var data = result.data;

				if (result.success) {

					if(isKam){
						vm.set('dealerCareData.' + PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.responsibleSalesAreaKamUserName.name, data.responsibleKamUserName);
					}
					else{
						vm.set('dealerCareData.' + PSAFS.modelGen.dealer.DealerCareDataOTOModel.metadata.responsibleSalesAreaB2bUserName.name, data.responsibleB2bUserName);
					}
					vm.notify();
				}

			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	keyValueRenderer: function (val) {
		return Ext.isObject(val) ? val.text : val;
	},

	onPreferredSalesAreaChange: function (c, newVal) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			preferredSalesAreaCombo = v.lookupReference('preferredSalesAreaCombo'),
			val = Ext.isObject(newVal) ? newVal.id : newVal;

		if (val === PSAFS.EnumMetadata.system.SalesAreaType.constants.DEFAULT.name) {
			/**
			 * @type{PSAFS.dealer.DealerCareDataOTO} dealerCareData
			 */
			var dealerCareData = vm.get('dealerCareData');
			var salesAreaId = Ext.isObject(dealerCareData.salesArea) ? dealerCareData.salesArea.id : null;

			vm.set('preferredSalesAreaComboMB', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
			preferredSalesAreaCombo.allowBlank = true;
			preferredSalesAreaCombo.setValue(null);
			preferredSalesAreaCombo.reset();
			me.readResponsibleUserForSalesArea(salesAreaId, false);
		}
		else {
			vm.set('preferredSalesAreaComboMB', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			preferredSalesAreaCombo.allowBlank = false;
			preferredSalesAreaCombo.validate();
		}

		vm.notify();
	},

	onPreferredSalesAreaSelect: function (c, record) {
		var me = this,
			salesAreaId = record.getId();

		me.readResponsibleUserForSalesArea(salesAreaId, false);
	}
});