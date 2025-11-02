/**
 * CustomerCarBonus - FinancingData
 *
 * @author petr.darbujan
 * @since 27.12.2018
 */
Ext.define('PSAFS.view.customer.carbonus.utils.CustomerCarBonusFinancingData', {
	extend: 'Ext.form.FieldSet',
	alias: 'widget.psafsCustomerCarBonusFinancingData',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.RadioGroup',
		'BC.component.form.TextField',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.field.Radio',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.form.FormDisplayField',
		'PSAFS.i18n',
		'PSAFS.modelGen.car.CarBonusApplicationFinancingDataOTOModel',
		'PSAFS.view.customer.carbonus.utils.CustomerCarBonusFinancingDataController',
		'PSAFS.view.customer.carbonus.utils.CustomerCarBonusFinancingDataViewModel'
	],

	controller: /*  */ 'psafsCustomerCarBonusFinancingDataController',
	viewModel: { type: 'psafsCustomerCarBonusFinancingDataViewModel' },

	config: {
		/**
		 * @type {PSAFS.car.CarBonusApplicationFinancingDataOTO}
		 */
		financingData: undefined
	},

	publishes: 'financingData',

	listeners: {
		beforeswitchmode: 'onBeforeSwitchChange'
	},

	title: '<strong>' + PSAFS.i18n.text.PSA_BANK_PRODUKTE + '</strong>',
	height: 184,
	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	items: [
		{
			xtype: 'bcDisplayField',
			value: PSAFS.i18n.text.ABWICKLUNG_VOR_DEM_JAHR_2019,
			defaultBindProperty: null,
			bind: {
				hidden: '{noneTextHidden}'
			}
		},
		{
			xtype: 'bcDisplayField',
			value: PSAFS.i18n.text.WIRD_EIN_PRODUKT_DER_PSA_BANK_GENUTZT_,
			defaultBindProperty: null,
			hidden: true,
			bind: {
				hidden: '{!noneTextHidden}'
			}
		},
		{
			xtype: 'bcRadioGroup',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
			defaultBindProperty: null,
			reference: 'firstRG',
			name: 'firstRG',
			allowBlank: true,
			blankText: PSAFS.i18n.text.carBonus.group.blankText.SUBVENTIONIERTEN_PRODUKT,
			hidden: true,
			value: 'null',
			bind: {
				hidden: '{!noneTextHidden}',
				value: '{firstRadioGroupValue}'
			},
			fieldLabel: '',
			columns: 1,
			vertical: true,
			autoHeight: true,
			usesPrimitiveValue: true,
			listeners: {
				change: 'onFirstRadioGroupChange',
				validitychange: 'onRadioGroupValidityChange'
			},
			defaults: {
				defaultBindProperty: null,
				name: 'firstRG'
			},
			items: [
				{
					boxLabel: BC.i18n.text.common.item.trueText.TEXT,
					inputValue: 'yes'
				},
				{
					xtype: 'container',
					layout: { type: 'hbox' },
					disabled: false,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
					items: [
						{
							xtype: 'bcTextField',
							fieldLabel: PSAFS.i18n.text.ANFRAGE_NR,
							metadata: PSAFS.modelGen.car.CarBonusApplicationFinancingDataOTOModel.metadata.bankProductNumber,
							emptyText: PSAFS.i18n.text.KOMPLETT___Z_B___2037096_1_,
							width: 220,
							defaultBindProperty: null,
							allowBlank: false,
							margin: '0 24',
							bind: {
								behavior: '{bankProductNumberBehavior}',
								value: '{financingData.bankProductNumber}'
							},
							listeners: {
								change: 'onBankProductNumberChange',
								blur: 'onBankProductNumberBlur'
							}
						},
						{
							style: 'margin-left: -7px; margin-top: 3px',
							bind: {
								behavior: '{originalBankProductNumberBehavior}',
								hidden: '{!originalBankProductNumber}',
								html: '{originalBankProductNumber}'
							}
						}
					]
				},
				{
					boxLabel: BC.i18n.text.common.item.falseText.TEXT,
					inputValue: 'no'
				}
			]
		},
		{
			xtype: 'container',
			margin: '-10 0 0 24',
			hidden: true,
			bind: {
				hidden: '{secondRadioGroupContainerHidden}'
			},
			items: [
				{
					xtype: 'psafsFormDisplayField',
					value: PSAFS.i18n.text.FINANCIERUNG_LEASING_UBER_ANDEREN_FINANZDIENSTLEISTER,
					defaultBindProperty: null
				},
				{
					xtype: 'bcRadioGroup',
					reference: 'secondRadioGroup',
					modeBehavior: null,
					name: 'secondRG',
					defaultBindProperty: null,
					allowBlank: true,
					blankText: PSAFS.i18n.text.carBonus.group.blankText.SUBVENTIONIERTEN_PRODUKT,
					bind: {
						value: '{secondRadioGroupValue}',
						behavior: '{secondRadioGroupBehavior}'
					},
					listeners: {
						change: 'onSecondRadioGroupChange',
						validitychange: 'onRadioGroupValidityChange'
					},
					fieldLabel: '',
					columns: 1,
					vertical: true,
					autoHeight: true,
					usesPrimitiveValue: true,
					defaults: {
						defaultBindProperty: null,
						name: 'secondRG'
					},
					isValid: function () {
						var me = this;
						return me.disabled || me.hidden || Ext.isEmpty(me.getErrors());
					},
					items: [
						{
							xtype: 'container',
							layout: 'hbox',
							//Radio group masks its items if it get disabled and if the item is a container then whole container is masked - gray box - we do not want it
							mask: Ext.emptyFn,
							items: [
								{
									xtype: 'radio',
									boxLabel: BC.i18n.text.common.item.trueText.TEXT,
									inputValue: PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.FINANCING_PROVIDER.name,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
								},
								{
									xtype: 'bcKeyValueCombo',
									metadata: PSAFS.modelGen.car.CarBonusApplicationFinancingDataOTOModel.metadata.financingProvider,
									reference: 'financingProvider',
									defaultBindProperty: null,
									allowBlank: false,
									margin: '0 24',
									width: 300,
									bind: {
										behavior: '{financingProviderComboBehavior}',
										store: '{financingProvidersStore}',
										selection: '{financingData.financingProvider}'
									}
								}
							]
						},
						{
							boxLabel: PSAFS.i18n.text.BARGASCHAFT,
							inputValue: PSAFS.EnumMetadata.car.CarBonusApplicationFinancingType.constants.OTHER.name,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
						}
					]
				}
			]
		}
	],

	/**
	 * Updater for the financingData config property
	 * @param {PSAFS.car.CarBonusApplicationFinancingDataOTO / null} newData
	 */
	updateFinancingData: function (newData) {
		this.getViewModel().set('financingData', newData || null);
	}
});
