/**
 * Market Mandant System Configuration Detail Controller
 *
 * @author mariia.myhulia
 * @since 14.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.marketMandant.dialog.MarketMandantSystemConfigurationDetailController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsMarketMandantSystemConfigurationDetailController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationITOModel',
		'PSAFS.modelGen.system.MandantKeyValueOTOModel'
	],

	refreshPending: false,

	onRefresh: function () {
		const v = this.getView();

		v.setLoading(true);

		const me = this,
			vm = me.getViewModel(),
			url = 'systemConfiguration/getMarketMandantSystemConfigurationDetail.json',
			params = {
				systemConfigurationId: vm.get('systemConfigurationId')
			};

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.admin.system.MarketMandantSystemConfigurationDetailOTO} */
				const data = result.data;

				if (result.success && data) {
					Ext.suspendLayouts();
					vm.set('marketMandantDetail', data);
					vm.getStore('centralAccountActorTypeListStore').loadRawData(data.centralAccountActorTypeList);
					Ext.resumeLayouts(true);
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onEdit: function () {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	validateMarketMandantSystemConfigurationAttributes: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading(true);

		const url = 'systemConfiguration/validateMarketMandantSystemConfigurationAttributes.json';

		const params = {
			systemConfigurationId: vm.get('systemConfigurationId'),
			isFinancialApprovalSupported: vm.get('marketMandantDetail.financialApprovalSupported'),
			isProfitabilityStudyMandatoryForFinancialApproval: vm.get('marketMandantDetail.profitabilityStudyMandatoryForFinancialApproval'),
			isScoringToolSupported: vm.get('marketMandantDetail.scoringToolSupported'),
			isScoringToolSupportedForAllDealers: vm.get('marketMandantDetail.scoringToolSupportedForAllDealers'),
			maxAutomaticSolicitationCarPoolsRatioThreshold: vm.get('marketMandantDetail.maxAutomaticSolicitationCarPoolsRatioThreshold'),
			maxAutomaticSolicitationCarPoolCarCountRatioThreshold: vm.get('marketMandantDetail.maxAutomaticSolicitationCarPoolCarCountRatioThreshold'),
			minAutomaticSolicitationCarCountThreshold: vm.get('marketMandantDetail.minAutomaticSolicitationCarCountThreshold')
		};

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type {PSAFS.admin.system.MarketMandantSystemConfigurationValidationResultOTO} */
				const res = result.data

				if (result.success) {
					const marketMandantDetail = vm.get('marketMandantDetail');
					Ext.merge(marketMandantDetail, res);
					vm.set('marketMandantDetail', marketMandantDetail);
					vm.notify();
				}
			}).always(v.setLoading.bind(v, false))
			.done();

	},

	onCancelEdit: function () {
		if (this.getViewModel().get('dialogMode') === BC.utils.BehaviorUtils.modes.edit) {
			this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.view);
			this.onRefresh();
		} else {
			this.getView().destroy();
		}
	},

	onMarketSelect: function (combo) {
		const me = this,
			vm = me.getViewModel();

		if (vm.get('subTabMode') !== BC.utils.BehaviorUtils.modes.view) {
			if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {

				vm.set('marketMandantDetail.mandant', null);
				vm.notify()
			}
		}
	},

	onMandantSelect: function (combo, newValue) {
		const me = this,
			vm = me.getViewModel();
		if (vm.get('subTabMode') !== BC.utils.BehaviorUtils.modes.view) {
			if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
				vm.set('marketMandantDetail.mandant', null);
			}
		}
		if (newValue) {
			vm.set('marketMandantDetail.mandantCode', newValue.get(PSAFS.modelGen.system.MandantKeyValueOTOModel.metadata.mandantCode.name));
		}
	},


	onSave: function () {
		const me = this,
			v = me.getView();

		const vm = me.getViewModel(),
			params = this.createChangedMarketMandantDataITO(),
			url = 'systemConfiguration/modifyMarketMandantSystemConfiguration.json';

		this.doSave(url, params, vm, v);
	},

	/**
	 * @return {PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationITOModel}
	 */
	createChangedMarketMandantDataITO: function () {
		const vm = this.getViewModel(),
			marketMandantDetail = vm.get('marketMandantDetail');

		/** @type {PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationITOModel} */
		const r = BC.utils.RecordUtils.getByTOMetadata(marketMandantDetail, PSAFS.modelGen.admin.system.MarketMandantSystemConfigurationITOModel.metadata);
		return r;
	},


	doSave: function (url, params, vm, v) {
		const me = this;

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				if (result.success) {
					me.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
					v.fireEvent('datachanged', v);
				} else {

				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.form.field.Field} field
	 * @param {Object} newValue
	 */
	onChange: function (field, newValue) {
		const me = this,
			vm = me.getViewModel();

		if (field.hasFocus && field.mode === BC.utils.BehaviorUtils.modes.edit) {
			vm.set('marketMandantDetail.' + field.getMetadata().name, newValue);
			vm.notify();
			me.validateMarketMandantSystemConfigurationAttributes()
		}
	}
});