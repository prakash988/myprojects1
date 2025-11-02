/**
 * Profitability Study Car Model Dialog Controller
 *
 * @author bretislav.kindl
 * @since 13.01.2022
 */
Ext.define('PSAFS.view.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsProfitabilityStudyCarModelDialogController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.NumberUtils',
		'PSAFS.i18n'
	],


	onRefresh: function (){
		const me = this,
			vm = me.getViewModel(),
			dlg = me.getView();

		dlg.setLoading(true);

		const params = {
			protocolCarModelId: vm.get('protocolCarModelId')
		}

		BC.utils.RequestUtils
			.ajax({
				url: vm.get('jsonController') + '/readProfitabilityStudyCarModelDetail.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.profitability.ProfitabilityStudyCarModelDetailOTO} data
				 */
				var data = result.data;
				if (result.success) {
					vm.set('dialogData', data);
				}

			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onClose: function (){
		const v = this.getView();
		v.destroy();
	},

	renderPercentage: function (value){
		if(value){
			return BC.utils.CommonUtils.numberFormat(value, BC.utils.NumberUtils.formats.DECIMAL_PERCENT);
		}else{
			return '';
		}
	},

	renderPrice: function (value){
		if(value) {
			const vm = this.getViewModel();
			return BC.utils.CommonUtils.numberFormat(value, BC.utils.NumberUtils.formats.DECIMAL) + ' ' + vm.get('dialogData.currencySymbol');
		}else{
			return '';
		}
	},

	renderDistanceUnit: function (value){
		if(value){
			const vm = this.getViewModel();
			return BC.utils.CommonUtils.numberFormat(value, BC.utils.NumberUtils.formats.INTEGER) + ' ' + vm.get('dialogData.distanceUnitType');
		}else{
			return '';
		}
	},

	renderMonth: function (value){
		if(value){
			return BC.utils.CommonUtils.numberFormat(value, BC.utils.NumberUtils.formats.INTEGER) + ' ' + PSAFS.i18n.text.protocol.detail.discount.dialog.ProfitabilityStudyCarModelDialogController.month.UNIT;
		}else{
			return '';
		}
	}
});