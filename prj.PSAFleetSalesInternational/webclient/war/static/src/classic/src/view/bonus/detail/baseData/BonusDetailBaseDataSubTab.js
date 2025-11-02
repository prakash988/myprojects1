/**
 * Bonus Detail Base Data Sub Tab
 *
 * @author bretislav.kindl
 * @since 04.08.2021
 */
Ext.define('PSAFS.view.bonus.detail.baseData.BonusDetailBaseDataSubTab', {
	extend: 'BC.component.form.FormPanel',
	alias: 'widget.psafsBonusDetailBaseDataSubTab',

	mixins: ['BC.component.tab.mixin.SubTabMixin'],

	requires: [
		'BC.component.form.DateField',
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.form.NumberField',
		'BC.component.form.TextArea',
		'BC.component.form.TextField',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.layout.container.Form',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel',
		'PSAFS.modelGen.system.AreaAssigmentOTOModel',
		'PSAFS.view.bonus.detail.baseData.BonusDetailBaseDataSubTabController',
		'PSAFS.view.bonus.detail.baseData.BonusDetailBaseDataSubTabViewModel'
	],

	uses: [
		'BC.utils.NumberUtils',
		'Ext.util.Format'
	],

	controller: 'psafsBonusDetailBaseDataSubTabController',
	viewModel: { type: 'psafsBonusDetailBaseDataSubTabViewModel' },

	modeHolder: true,
	bind: {
		mode: '{subTabMode}'
	},
	scrollable: true,

	title: PSAFS.i18n.text.view.bonus.detail.baseData.BonusDetailBaseDataSubTab.TITLE,


	/**
	 * @event createNewBonusResult
	 * @param {BC.view.panel.SlaveTab} subTab
	 * @param {PSAFS.bonus.base.BonusCreationResultOTO} bonusCreationResult
	 */

	/**
	 * @event datachanged
	 * @param @param {BC.view.panel.SlaveTab} subTab
	 */

	markEditableFields: true,
	bindToRecord: 'bonusBaseData',

	layout: {
		type: 'vbox'
	},

	fieldDefaults: {
		labelWidth: 160
	},

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			bind: {
				permissionLevel: '{bonusBaseData.bonusBaseDataModificationPermissionLevel}'
			}
		}),
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onEditCancel',
			hidden: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
		})
	],

	items: [
		{
			xtype: 'fieldset',
			title: PSAFS.i18n.text.view.bonus.detail.baseData.BonusDetailBaseDataSubTab.FIELDSET,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			padding: '2 0 5 0',
			width: 1200,
			items: [
				{
					xtype: 'container',
					layout: {
						type: 'hbox'
					},
					padding: '0 14 10',
					style: 'border-bottom: 1px solid lightgrey;',
					items: [
						{
							xtype: 'container',
							layout: {
								type: 'form'
							},
							items: [
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									items: [
										{
											xtype: 'bcKeyValueCombo',
											fieldLabel: PSAFS.i18n.text.MARKET,
											metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.market,
											permissionLevel: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.marketFieldPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											defaultBindProperty: 'selection',
											listeners: {
												select: 'onMarketSelect'
											},
											width: 360
										},
										{
											xtype: 'bcDisplayField',
											metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.marketCode,
											permissionLevel: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.marketFieldPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											iconMapper: PSAFS.IconClassMap.marketCode,
											margin: '0 0 0 10',
											width: 30
										}
									]
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									items: [
										{
											xtype: 'bcKeyValueCombo',
											fieldLabel: PSAFS.i18n.text.BRAND,
											metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.mandant,
											permissionLevel: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.mandantFieldPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											defaultBindProperty: 'selection',
											queryCaching: false,
											forceSelection: true,
											bind: {
												store: '{mandantStore}'
											},
											listeners: {
												select: 'onMandantSelect'
											},
											width: 360

										},
										{
											xtype: 'bcDisplayField',
											metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.mandantCode,
											permissionLevel: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.mandantFieldPermissionLevel,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											iconMapper: PSAFS.IconClassMap.mandantCode,
											margin: '0 0 0 10',
											width: 30
										}
									]
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									items: [
										{
											xtype: 'bcKeyValueCombo',
											fieldLabel: PSAFS.i18n.text.view.bonus.detail.baseData.BonusDetailBaseDataSubTab.BONUSOWNERAREA,
											metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.bonusOwnerArea,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											defaultBindProperty: 'selection',
											queryCaching: false,
											queryParam: 'query',
											minChars: 2,
											forceSelection: true,
											bind: {
												store: '{bonusOwnerStore}',

											},
											listeners: {
												select: 'onBonusOwnerSelect'
											},
											listConfig: {
												width: 250
											},
											matchFieldWidth: false,
											tpl: Ext.create('Ext.XTemplate',
												'<tpl for=".">',
												'<div class="x-boundlist-item" style="border-bottom:1px solid #f0f0f0;">',
												'<div>{text} &nbsp; {responsibleUserName}</div>',
												'</div>',
												'</tpl>'
											),
											width: 250,
										},
										{
											xtype: 'bcDisplayField',
											metadata: [
												PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.bonusOwnerArea,
												PSAFS.modelGen.system.AreaAssigmentOTOModel.metadata.responsibleUserName
											],
											tooltip: true,
											margin: '0 0 0 10',
											width: 160
										}
									]
								}
							]
						},
						{
							xtype: 'container',
							layout: {
								type: 'vbox'
							},
							flex: 1,
							defaults: {
								labelWidth: 110
							},
							margin: '0 0 0 60',
							items: [
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.CREATE_DATE1,
									metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.createdAt,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForCreateOnly
								},
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.CHANGE_DATE,
									metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.changedAt,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForCreateOnly
								}
							]
						},
						{
							xtype: 'container',
							layout: {
								type: 'vbox'
							},
							flex: 1,
							defaults: {
								labelWidth: 110
							},
							items: [
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.CREATE_USER,
									metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.createdByUserName,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForCreateOnly
								},
								{
									xtype: 'bcDisplayField',
									fieldLabel: PSAFS.i18n.text.CHANGE_USER,
									metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.changedByUserName,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForCreateOnly
								}
							]
						}
					]
				},
				{
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					items: [
						{
							xtype: 'container',
							layout: {
								type: 'vbox',
								align: 'stretch'
							},
							padding: '14 14',
							items: [
								{
									xtype: 'bcKeyValueCombo',
									fieldLabel: PSAFS.i18n.text.view.bonus.detail.baseData.BonusDetailBaseDataSubTab.BONUSRECIPIENTTYPE,
									forceSelection: true,
									metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.bonusRecipientType,
									permissionLevel: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.bonusRecipientTypeFieldPermissionLevel,
									reference: 'recipientTypeField',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									queryMode: 'local',
									bind: {
										store: '{bonusRecipientTypeStore}'
									},
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									defaults: {
										xtype: 'bcDateField',
										formatText: ''
									},
									items: [
										{
											fieldLabel: PSAFS.i18n.text.PERIOD,
											metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.validSince,
											reference: 'validSinceField',
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											permissionLevel: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.validUntilFieldPermissionLevel,
											bind: {
												maxValue: '{bonusBaseData.validUntil}',
											},
											width: 350
										},
										{
											fieldLabel: PSAFS.i18n.text.TILL,
											metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.validUntil,
											reference: 'validUntilField',
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											permissionLevel: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.validSinceFieldPermissionLevel,
											bind: {
												minValue: '{bonusBaseData.validSince}'
											},
											bindOn: 'both',
											labelWidth: 55,
											labelAlign: 'right',
											padding: '0 0 0 10px',
											flex: 1
										}]
								},
								{
									xtype: 'fieldcontainer',
									layout: 'hbox',
									margin: '0',
									defaults: {
										margin: '3 0 0 0',
										bindOn: 'both',
										modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
									},
									items: [
										{
											xtype: 'bcTextField',
											fieldLabel: PSAFS.i18n.text.view.bonus.detail.baseData.BonusDetailBaseDataSubTab.BONUSNAME,
											metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.bonusName,
											allowBlank: false,
											labelWidth: 160,
											flex: 1
										},
										{
											xtype: 'bcTextField',
											margin: '3 0 0 3',
											metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.bonusShortName,
											allowBlank: false,
											width: 80
										}
									]
								},
								{
									xtype: 'bcLocalizedEnumCombo',
									enumName: PSAFS.EnumMetadata.bonus.BonusType.systemName,
									fieldLabel: PSAFS.i18n.text.view.bonus.detail.baseData.BonusDetailBaseDataSubTab.BONUSTYPE,
									forceSelection: true,
									editable: false,
									allowBlank: false,
									metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.bonusType,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForEdit,
									listeners: {
										select: 'onBonusTypeSelected'
									}
								},
								{
									xtype: 'bcLocalizedEnumCombo',
									enumName: PSAFS.EnumMetadata.bonus.ReferenceDateType.systemName,
									fieldLabel: PSAFS.i18n.text.view.bonus.detail.baseData.BonusDetailBaseDataSubTab.REFERENCEDATETYPE,
									forceSelection: true,
									editable: false,
									allowBlank: false,
									metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.referenceDateType,
									permissionLevel: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.referenceDateTypeFieldPermissionLevel,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
								},
								{
									xtype: 'bcNumberField',
									fieldLabel: PSAFS.i18n.text.view.bonus.detail.baseData.BonusDetailBaseDataSubTab.TOTALAMOUNT,
									metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.totalAmount,
									permissionLevel: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.totalAmountFieldPermissionLevel,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									bind: {
										emptyText: '{bonusBaseData.currencySymbol}'
									},
									format: function (value) {
										const currencySymbol = this.lookupViewModel().get('bonusBaseData.' + PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.currencySymbol.name);

										return (value)
											? Ext.util.Format.number(value, BC.utils.NumberUtils.formats.DECIMAL + ' ' + currencySymbol)
											: null;
									},
									width: 300
								},
								{
									xtype: 'bcDateField',
									fieldLabel: PSAFS.i18n.text.view.bonus.detail.baseData.BonusDetailBaseDataSubTab.PAYMENTDATE,
									metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.paymentDate,
									permissionLevel: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.paymentDateFieldPermissionLevel,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									width: 300
								},
								{
									xtype: 'bcKeyValueCombo',
									fieldLabel: PSAFS.i18n.text.view.bonus.detail.baseData.BonusDetailBaseDataSubTab.BONUSSTATE,
									metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.bonusState,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
									defaultBindProperty: 'selection',
									queryCaching: false,
									forceSelection: true,
									bind: {
										store: '{bonusStateStore}',
										disabled: '{!bonusBaseData.bonusType}'
									},
									listeners: {
										select: 'onBonusStateSelect'
									},
									width: 360
								},
								{
									xtype: 'container',
									layout: {
										type: 'hbox'
									},
									height: 120,
									items: [
										{
											xtype: 'bcTextArea',
											labelAlign: 'top',
											fieldLabel: PSAFS.i18n.text.view.bonus.detail.baseData.BonusDetailBaseDataSubTab.COMMENT,
											metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.comment,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											width: 300
										},
										{
											xtype: 'bcTextArea',
											labelAlign: 'top',
											margin: '0 0 0 10',
											fieldLabel: PSAFS.i18n.text.view.bonus.detail.baseData.BonusDetailBaseDataSubTab.INTERNALCOMMENT,
											metadata: PSAFS.modelGen.bonus.base.BonusBaseDataOTOModel.metadata.internalComment,
											modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
											width: 300
										}
									]
								},
							]
						}
					]
				}

			]
		}
	]
});