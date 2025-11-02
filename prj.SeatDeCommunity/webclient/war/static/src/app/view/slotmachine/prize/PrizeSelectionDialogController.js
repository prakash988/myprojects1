/**
 * Prize selection dialog controller
 *
 * @author simon.kohout
 * @since 10.08.2017
 */
Ext.define('SDSC.view.slotmachine.prize.PrizeSelectionDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscPrizeSelectionDialogController',

	uses: [
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDSC.EnumMetadata',
		'SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeParameterITOModel',
		'SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeSelectionITOModel'
	],

	onPrizeSelectionDialogShow: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: me.resolveControllerUrl('readSlotMachinePrizeSelectionData.json'),
				tContext: vm.get('tContext'),
				params: {
					lotteryDrawId: vm.get('lotteryDrawId')
				}
			})
			.then(function (result) {
				/** @type SDSC.lottery.slotmachine.SlotMachinePrizeSelectionDataOTO  */
				var data = result.data;

				if (result.success && data) {
					vm.set('slotMachinePrizeSelectionData', data);
					vm.set('slotMachinePrizeParameterData', null);

					vm.notify();
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 *
	 * @param component
	 * @param {SDSC.lottery.slotmachine.SlotMachinePrizeOTO} value
	 */
	onPrizeSelectionChange: function (component, value) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel();

		if (value && value.parametersRequired) {
			v.setLoading();

			BC.utils.RequestUtils
				.ajax({
					url: me.resolveControllerUrl('readSlotMachinePrizeParameterData.json'),
					tContext: vm.get('tContext'),
					params: {
						lotteryPrizeId: value.lotteryPrizeId,
						lotteryDrawId: vm.get('lotteryDrawId')
					}
				})
				.then(function (result) {
					/** @type SDSC.lottery.slotmachine.SlotMachinePrizeParameterDataOTO  */
					var data = result.data;

					if (result.success && data) {
						vm.set('slotMachinePrizeParameterData', data);
						vm.notify();

						v.center();
					}
				})
				.always(v.setLoading.bind(v, false))
				.done();
		} else {
			vm.set('slotMachinePrizeParameterData', null);
		}
	},

	onSelectPrize: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/** @type SDSC.lottery.slotmachine.SlotMachinePrizeOTO */
			prizeParameterData = vm.get(SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeSelectionITOModel.metadata.prizeParameterList.name),
			prizeParameterList = me.transformPrizeParameterObjectToList(prizeParameterData);

		vm.set('filledParameterList', prizeParameterList);
		vm.notify();

		if (!prizeParameterList || prizeParameterList.length === 0) {
			this.onAcceptPrize();
		} else {
			//HPTASK Can we remove the confirm dialog?
			this.onAcceptPrize();
			//v.getConfirmationDialog().show();
		}

	},

	imageFieldRenderer: function (value) {
		if (!value) {
			return;
		}
		return '<img style="width:150px;height:150px;", src="system/readImage.downmedia?imageId=' + value + '">';
	},

	transformPrizeParameterObjectToList: function (prizeParameterData) {
		var result = [],
			parameterItem;

		for (var key in prizeParameterData) {
			if (prizeParameterData.hasOwnProperty(key)) {
				parameterItem = prizeParameterData[key];
				result.push(parameterItem);
			}
		}
		return result;
	},

	transformPrizeParameterOTOToITOList: function (prizeParameterData) {
		var result = [],
			defaultITO = BC.utils.RecordUtils.createNullTOByMetadata(SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeParameterITOModel.metadata),
			/**@type SDSC.lottery.slotmachine.SlotMachinePrizeParameterITO*/
			itoItem,
			/**@type SDSC.lottery.slotmachine.SlotMachinePrizeParameterOTO*/
			otoItem;

		for (var i = 0; i < prizeParameterData.length; i++) {
			otoItem = prizeParameterData[i];
			itoItem = {};

			itoItem.slotMachinePrizeParameterId = otoItem.slotMachinePrizeParameterId;

			if (otoItem.parameterType === SDSC.EnumMetadata.competition.LotteryPrizeParameterType.constants.OPTION.name) {
				itoItem.prizeParameterDefinitionOptionId = otoItem.value;
			} else {
				itoItem.value = otoItem.value;
			}

			Ext.applyIf(itoItem, defaultITO);
			result.push(itoItem);
		}
		return result;

	},

	onAcceptPrize: function () {
		var me = this,
			mSlotMachinePrizeSelectionITOModel = SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeSelectionITOModel.metadata,
			v = me.getView(),
			vm = me.getViewModel(),
			lotteryDrawId = vm.get('lotteryDrawId'),
			/** @type SDSC.lottery.slotmachine.SlotMachinePrizeOTO */
			selectedPrizeData = vm.get('selectedPrizeData'),
			prizeParameterOTOList = vm.get('filledParameterList'),
			prizeParameterITOList = me.transformPrizeParameterOTOToITOList(prizeParameterOTOList),
			data = {};

		data[mSlotMachinePrizeSelectionITOModel.prizeParameterList.name] = prizeParameterITOList;
		data[mSlotMachinePrizeSelectionITOModel.lotteryPrizeId.name] = selectedPrizeData ? selectedPrizeData.lotteryPrizeId : selectedPrizeData;
		data[mSlotMachinePrizeSelectionITOModel.lotteryDrawId.name] = lotteryDrawId;

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: me.resolveControllerUrl('selectSlotMachinePrize.json'),
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(data)
			})
			.then(function (result) {
				if (result.success) {
					v.fireEvent('datachanged');
					v.getConfirmationDialog().close();
					v.close();
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();

	},

	onDeclinePrize: function () {
		var me = this,
			v = me.getView();

		v.getConfirmationDialog().close();
	},

	resolveControllerUrl: function (url) {
		var controllerUrl = this.getViewModel().get('slotMachineControllerUrl') || 'slotMachine';
		return controllerUrl + '/' + url;
	}
});