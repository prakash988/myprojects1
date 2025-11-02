/**
 * Scoring Kpi Dialog Controller
 *
 * @author ilja.meleskevic
 * @since 13/09/2023
 */
Ext.define('PSAFS.view.protocol.scoringKpi.dialog.ScoringKpiValueDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsScoringKpiValueDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.scoring.kpi.ChangedScoringKpiValueITOModel',
		'PSAFS.modelGen.protocol.scoring.kpi.NewScoringKpiValueITOModel'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			url = (me.isCreate(vm))
				? 'scoringKpi/readScoringKpiValueDetailForNew.json'
				: 'scoringKpi/readScoringKpiValueDetail.json',
			params = (me.isCreate(vm))
				? {}
				: { scoringKpiValueId: vm.get('scoringKpiValueId') };


		v.setLoading(true);


		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {

				/** @type{PSAFS.protocol.scoring.kpi.ScoringKpiValueDetailOTO} */
				const data = result.data;

				if (result.success === true && data) {
					vm.set('scoringKpiValueDetail', data);
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onCancelEdit: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		me.clearFields();
		if (vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.edit) {
			vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
			this.onRefresh();
		} else {
			v.destroy();
		}
	},

	onEdit: function () {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	clearFields: function () {
		const me = this,
			vm = me.getViewModel();
		vm.set('scoringKpiValueDetail.' + PSAFS.modelGen.protocol.scoring.kpi.NewScoringKpiValueITOModel.metadata.volumeFrom.name, null);
		vm.set('scoringKpiValueDetail.' + PSAFS.modelGen.protocol.scoring.kpi.NewScoringKpiValueITOModel.metadata.points.name, null);
		vm.set('scoringKpiValueDetail.volumeTo', null);
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @return {PSAFS.protocol.scoring.kpi.NewScoringKpiValueITO}
	 */
	createNewScoringKpiValueRuleITO: function (vm) {
		/** @type {PSAFS.protocol.scoring.kpi.NewScoringKpiValueITO} */
		const r = BC.utils.RecordUtils.getByTOMetadata(vm.get('scoringKpiValueDetail'), PSAFS.modelGen.protocol.scoring.kpi.NewScoringKpiValueITOModel.metadata);

		return r;
	},


	/**
	 * @param {Ext.app.ViewModel} vm
	 * @return {PSAFS.protocol.scoring.kpi.ChangedScoringKpiValueITO}
	 */

	createChangedScoringKpiValueRuleITO: function (vm) {
		/** @type {PSAFS.protocol.scoring.kpi.ChangedScoringKpiValueITO} */
		const r = BC.utils.RecordUtils.getByTOMetadata(vm.get('scoringKpiValueDetail'), PSAFS.modelGen.protocol.scoring.kpi.ChangedScoringKpiValueITOModel.metadata);

		return r;
	},

	validateScoringKpiValueAttributes: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.protocol.scoring.kpi.ScoringKpiValueDetailOTO} scoringKpiValueDetail
			 */
			scoringKpiValueDetail = vm.get('scoringKpiValueDetail');

		let params = {
			marketId: scoringKpiValueDetail.market.id,
			scoringKpiType: scoringKpiValueDetail.scoringKpiType,
			scoringValueId: scoringKpiValueDetail.scoringKpiValueId,
			volumeFrom: scoringKpiValueDetail.volumeFrom,
		};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'scoringKpi/validateScoringKpiValueAttributes.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.protocol.scoring.kpi.ScoringKpiValueValidationResultOTO} data
				 */
				const data = result.data;

				if (result.success) {
					let record = vm.get('scoringKpiValueDetail');
					Ext.merge(record, data);
					vm.set('scoringKpiValueDetail', record);

					vm.notify();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onSave: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			url = (this.isCreate(vm))
				? 'scoringKpi/createScoringKpiValue.json'
				: 'scoringKpi/modifyScoringKpiValue.json';

		v.setLoading(true);

		if (!v.getForm().isValid()) {
			v.setLoading(false);
			return;
		}

		const params = (this.isCreate(vm))
			? this.createNewScoringKpiValueRuleITO(vm)
			: this.createChangedScoringKpiValueRuleITO(vm);

		v.setLoading(false);
		me.doSave(url, params);
	},

	onDelete: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		BC.Msg.confirm(
			BC.i18n.text.common.dlg.confirm.TITLE,
			PSAFS.i18n.text.common.msg.DELETE_ITEM_CONFIRMATION,
			function (button) {
				if (button === 'yes') {

					v.setLoading();

					const params = {
						scoringKpiValueId: vm.get('scoringKpiValueDetail.scoringKpiValueId'),
						changeTimestamp: vm.get('scoringKpiValueDetail.changeTimestamp')
					};

					BC.utils.RequestUtils
						.ajax({
							url: 'scoringKpi/deleteScoringKpiValue.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params),
						})
						.then(function (result) {
							if (result.success) {
								v.fireEvent('datachanged');
								v.destroy();
							}
						})
						.always(v.setLoading.bind(v, false))
						.done();
				}
			});
	},

	doSave: function (url, params) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();


		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success === true) {
					const data = result.data;

					vm.set('scoringKpiValueId', data.id);
					v.fireEvent('datachanged');
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}

			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @returns {boolean}
	 */
	isCreate: function (vm) {
		return (vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create);
	},

	/**
	 * @param {Object} newValue
	 */
	onMarketSelect: function (field, newValue) {
		const me = this,
			vm = me.getViewModel();
		if (this.getViewModel().get('dialogMode') !== BC.utils.BehaviorUtils.modes.view) {
			if ((field.hasFocus || (field.picker && field.picker.hasFocus)) && field.isValid()) {
				vm.set('scoringKpiValueDetail.' + PSAFS.modelGen.protocol.scoring.kpi.NewScoringKpiValueITOModel.metadata.marketId, newValue);
				this.clearFields();
			}
		}
	},

	/**
	 * @param {Ext.form.field.Field} field
	 * @param {Object} newValue
	 */
	onScoringTypeChange: function (field, newValue) {
		const me = this,
			vm = me.getViewModel();
		if (this.getViewModel().get('dialogMode') !== BC.utils.BehaviorUtils.modes.view) {
			if ((field.hasFocus || (field.picker && field.picker.hasFocus)) && field.isValid()) {
				vm.set('scoringKpiValueDetail.scoringKpiType', newValue);
				this.clearFields();
			}
		}
	},

	/**
	 * @param {Ext.form.field.Field} field
	 * @param {Object} newValue
	 */
	onVolumeFromChange: function (field, newValue) {
		const me = this,
			vm = me.getViewModel();
		if (this.getViewModel().get('dialogMode') !== BC.utils.BehaviorUtils.modes.view) {
			if ((field.hasFocus || (field.picker && field.picker.hasFocus)) && field.isValid()) {
				vm.set('scoringKpiValueDetail.volumeFrom', newValue);
				this.validateScoringKpiValueAttributes();
			}
		}
	},

	/**
	 * @param {Ext.form.field.Field} field
	 * @param {Object} newValue
	 */
	onScoringPointsChange: function (field, newValue) {
		const me = this,
			vm = me.getViewModel();
		if (this.getViewModel().get('dialogMode') !== BC.utils.BehaviorUtils.modes.view) {
			if ((field.hasFocus || (field.picker && field.picker.hasFocus)) && field.isValid()) {
				vm.set('scoringKpiValueDetail.points', newValue);
			}
		}
	},
});