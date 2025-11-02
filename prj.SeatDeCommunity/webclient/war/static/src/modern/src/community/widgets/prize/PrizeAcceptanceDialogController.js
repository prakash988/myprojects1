/**
 * TODO - add description
 *
 * @author vladislav.kostka
 * @since 16. 5. 2019
 */
Ext.define('SDSC.community.widgets.prize.PrizeAcceptanceDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscPrizeAcceptanceDialogController',

	requires: [
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.prize.PrizeAcceptanceITOModel'
	],

	onCropDialogShow: function (dlg) {
		dlg.show();
	},

	onShow: function (id) {
		var me = this,
			vm = me.getViewModel(),
			view = me.getView();

		id = id || view.prizeId;
		vm.set('prizeId', id);

		view.setMasked(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'prize/readPrizeAcceptanceData.json',
				params: { prizeId: id },
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				view.setMasked(false);
				/** @type {SDSC.prize.PrizeAcceptanceDataOTO}*/
				var data = result.data;
				var typeList = SDSC.EnumMetadata.prize.PrizeAcceptanceDecisionType.constants;
				if (result.success) {
					vm.set('prizeData', data);
					view.down('bcFormPanel').setValues(result.data);
					vm.set('prizeAcceptanceDecisionType.' + typeList.ACCEPT.name, false);
					if (data.availablePrizeAcceptanceDecisionTypeList.indexOf(typeList.ACCEPT.name) > -1) {
						vm.set('prizeAcceptanceDecisionType.' + typeList.ACCEPT.name, true);
					}
					vm.set('prizeAcceptanceDecisionType.' + typeList.REFUSE.name, false);
					if (data.availablePrizeAcceptanceDecisionTypeList.indexOf(typeList.REFUSE.name) > -1) {
						vm.set('prizeAcceptanceDecisionType.' + typeList.REFUSE.name, true);
					}
					vm.set('prizeAcceptanceDecisionType.' + typeList.PARTIAL_ACCEPTANCE.name, false);
					if (data.availablePrizeAcceptanceDecisionTypeList.indexOf(typeList.PARTIAL_ACCEPTANCE.name) > -1) {
						vm.set('prizeAcceptanceDecisionType.' + typeList.PARTIAL_ACCEPTANCE.name, true);
					}
					vm.notify();
				}
			})
			.done();
	},
	onSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = this.createPrizeAcceptanceITO();

		if (params) {
			v.setMasked(true);
			BC.utils.RequestUtils
				.ajax({
					url: 'prize/decidePrizeAcceptance.json',
					tContext: vm.get('tContext'),
					params: BC.utils.RequestUtils.encodeRequestParams(params)
				})
				.then(function (result) {
					v.setMasked(false);
					if (result.success) {
						v.fireEvent('datachanged');
						v.destroy();
					}
				})
				.done();
		}
	},

	/**
	 * @return {SDSC.prize.PrizeAcceptanceITO}
	 */
	createPrizeAcceptanceITO: function () {
		var vm = this.getViewModel(),
			v = this.getView(),
			formData = v.down('bcFormPanel').getValues(),
			/** @type {SDSC.prize.PrizeAcceptanceDataOTO}*/
			prizeData = Ext.apply(vm.get('prizeData'), formData),
			/** @type {SDSC.prize.PrizeAcceptanceITO} */
			metadata = SDSC.modelGen.prize.PrizeAcceptanceITOModel.metadata;

		if (!formData['prizeAcceptanceDecisionType']) {
			return null;
		} else if (formData['prizeAcceptanceDecisionType'] === SDSC.EnumMetadata.prize.PrizeAcceptanceDecisionType.constants.PARTIAL_ACCEPTANCE.name) {
			if (formData['acceptedPrizeCount'] === null || formData['acceptedPrizeCount'] < 1 || formData['acceptedPrizeCount'] > formData['count'] - 1) {
				return null;
			}
		} else {
			formData['acceptedPrizeCount'] = null;
		}

		var r = BC.utils.RecordUtils.getByTOMetadata(prizeData, metadata);
		return r;
	},

	onPrizeAcceptanceDecisionTypeChecked: function (checkBox) {
		var v = this.getView();
		var nbox = v.lookupReference('refAcceptedPrizeCount');
		if (nbox) {
			nbox.disable(true);
			nbox.setValue(null);
			if (checkBox.initialConfig.value === SDSC.EnumMetadata.prize.PrizeAcceptanceDecisionType.constants.PARTIAL_ACCEPTANCE.name) {
				nbox.enable();
			}
		}
	}
});