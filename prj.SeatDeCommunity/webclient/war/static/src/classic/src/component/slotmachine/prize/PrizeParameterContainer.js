/**
 * Prize parameter container
 *
 * @author simon.kohout
 * @since 11.08.2017
 */
Ext.define('SDSC.component.slotmachine.prize.PrizeParameterContainer', {
	extend: 'Ext.Container',
	alias: 'widget.sdscPrizeParameterContainer',


	uses: [
		'BC.component.form.KeyValueCombo',
		'BC.component.form.TextField',
		'BC.store.KeyValueStore',
		'BC.utils.CommonUtils',
		'Ext.data.proxy.Memory',
		'SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeParameterOTOModel'
	],


	config: {

		/**
		 * @type SDSC.lottery.slotmachine.SlotMachinePrizeParameterDataOTO
		 */
		prizeParameterData: undefined

	},

	scrollable: true,

	bindProperty: '',

	parameterTitle: '',

	fieldConfig: {},

	/**
	 *
	 * @param {SDSC.lottery.slotmachine.SlotMachinePrizeParameterDataOTO} prizeParameterData
	 */
	applyPrizeParameterData: function (prizeParameterData) {
		if (!this.rendered) {
			this.on({ afterrender: this.applyPrizeParameterData.bind(this, prizeParameterData), single: true });
			return;
		}

		this.removeAll(true, true);

		if (!prizeParameterData || !prizeParameterData.prizeParameterList) {
			return;
		}

		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
				var prizeParameterList = prizeParameterData.prizeParameterList,
					cSlotMachinePrizeParameterType = SDSC.EnumMetadata.competition.LotteryPrizeParameterType.constants,
					mSlotMachinePrizeParameterOTOModel = SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeParameterOTOModel.metadata,
					vm = this.lookupViewModel(),
					title = this.parameterTitle,
					me = this,
					defaultFieldConfig = this.fieldConfig || {},
					commonFieldConfig,
					/**@type SDSC.lottery.slotmachine.SlotMachinePrizeParameterOTO*/
					parameter,
					parameterType;

				if (title) {
					this.add({
						xtype: 'box',
						margin: '10 0 20 0',
						html: title
					});
				}

				vm.set(this.bindProperty, "");

				for (var i = 0; i < prizeParameterList.length; i++) {
					parameter = prizeParameterList[i];
					parameterType = parameter.parameterType.id;
					commonFieldConfig = Ext.apply({
						allowBlank: !parameter.mandatory,
						bind: {
							value: '{' + this.bindProperty + '.' + i + '.' + mSlotMachinePrizeParameterOTOModel.value.name + '}',
							fieldLabel: '{' + this.bindProperty + '.' + i + '.' + mSlotMachinePrizeParameterOTOModel.label.name + '}'
						}
					}, defaultFieldConfig);

					vm.set(this.bindProperty + '.' + i + '.' + mSlotMachinePrizeParameterOTOModel.slotMachinePrizeParameterId.name, parameter.slotMachinePrizeParameterId);
					vm.set(this.bindProperty + '.' + i + '.' + mSlotMachinePrizeParameterOTOModel.parameterType.name, parameterType);
					vm.set(this.bindProperty + '.' + i + '.' + mSlotMachinePrizeParameterOTOModel.value, parameter.value);
					vm.set(this.bindProperty + '.' + i + '.' + mSlotMachinePrizeParameterOTOModel.label.name, parameter.label);

					if (parameterType === cSlotMachinePrizeParameterType.EDIT.name) {
						this.add(Ext.apply(commonFieldConfig, { xtype: 'bcTextField' }));
					} else if (parameterType === cSlotMachinePrizeParameterType.OPTION.name) {
						this.add(
							Ext.apply(commonFieldConfig, {
									xtype: 'bcKeyValueCombo',
									forceSelection: true,
									editable: false,
									store: {
										type: 'bcKeyValueStore',
										proxy: {
											type: 'memory'
										},
										data: parameter.availableValueList
									},
									listeners: {
										'expand': function (cmp) {
											var UI = 'combo-picker-' + me.ui,
												picker = cmp.getPicker();

											picker.removeCls(UI);
											picker.addCls(UI);
										},
									}
								}
							)
						);
					} else {
						throw 'Unsupported parameter type [' + parameterType + ']';
					}
				}
			},
			this
		)
		;

		return prizeParameterData;
	}

})
;