/**
 * BonusCustomerRecipientSubTab
 *
 * @author solan
 * @since 05-Aug-21
 */
Ext.define('PSAFS.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsBonusCustomerRecipientSubTab',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.FormPanel',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.GridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.form.FieldSet',
		'Ext.grid.column.RowNumberer',
		'Ext.layout.container.VBox',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.bonus.customer.BonusCustomerItemOTOModel',
		'PSAFS.modelGen.bonus.customer.BonusProtocolItemOTOModel',
		'PSAFS.view.bonus.browse.BonusBrowseNewDialog',
		'PSAFS.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTabController',
		'PSAFS.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTabViewModel',
		'PSAFS.view.bonus.detail.customerRecipient.BonusRecipientNewDialog'
	],

	controller: /*  */ 'psafsBonusCustomerRecipientSubTabController',
	viewModel: { type: 'psafsBonusCustomerRecipientSubTabViewModel' },

	title: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.TITLE,

	/**
	 * @event datachanged
	 * @param {BC.view.panel.SlaveTab} subTab
	 */

	lazyItems: [
		{ xtype: 'psafsBonusRecipientNewDialog', lazyConfigName: 'bonusRecipientNewDialog' },
		{ xtype: 'psafsBonusBrowseNewDialog', lazyConfigName: 'bonusCustomerNewDialog' }
	],

	listeners: {
		render: 'onRefresh'
	},

	modeHolder: true,
	bind: {
		mode: '{subTabMode}'
	},

	scrollable: true,
	layout: 'vbox',

	items: [
		{
			xtype: 'bcFormPanel',
			layout: {
				type: 'vbox',
			},
			tbar: [
				PSAFS.component.Button.createButtonEdit({
					handler: 'onEdit',
					bind: {
						permissionLevel: '{customerRecipientData.bonusCustomerRecipientDataModificationPermissionLevel}'
					}
				}),
				PSAFS.component.Button.createButtonSave({
					handler: 'onSave',
					formBind: true,
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
				}),
				PSAFS.component.Button.createButtonCancel({
					handler: 'onEditCancel',
					modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
				})
			],
			items: [
				{
					html: '<b>' + PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.fieldSet.CLIENT + '</b>',
				},
				{
					xtype: 'bcGridPanel',
					enableColumnMove: false,
					enableColumnHide: false,
					minHeight: 130,
					width: 1000,
					border: true,
					bind: {
						store: '{customerStore}',
						selection: '{selectedCustomer}'
					},
					tbar: [
						PSAFS.component.Button.createButtonNew({
							text: undefined,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
							handler: 'onNewCustomer',
							hidden: true,
							bind: {
								permissionLevel: '{customerRecipientData.bonusCustomerAddingPermissionLevel}'
							}
						}),
						PSAFS.component.Button.createButtonDelete({
							text: undefined,
							modeBehavior: undefined,
							handler: 'onCustomerRemove',
							hidden: true,
							bind: {
								behavior: '{deleteCustomerButtonBehavior}'
							}
						})
					],

					columns: function () {
						const m = PSAFS.modelGen.bonus.customer.BonusCustomerItemOTOModel.metadata,
							getCol = BC.utils.ClassicGridUtils.getColumnByType;

						return [
							{ xtype: 'rownumberer' },
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.customerGrid.column.CUSTOMERCODE,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.customerGrid.column.CUSTOMERCODE_TOOLTIP,
								metadata: m.customerCode,
								cellTooltip: true,
								width: 140,
							}),
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.customerGrid.column.CUSTOMERNATIONALIDENT,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.customerGrid.column.CUSTOMERNATIONALIDENT_TOOLTIP,
								metadata: m.customerNationalIdent,
								cellTooltip: true,
								width: 150
							}),
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.customerGrid.column.CUSTOMERLEGALNAME,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.customerGrid.column.CUSTOMERLEGALNAME_TOOLTIP,
								metadata: m.customerLegalName,
								cellTooltip: true,
								width: 210
							}),
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.customerGrid.column.CUSTOMERTYPE,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.customerGrid.column.CUSTOMERTYPE_TOOLTIP,
								metadata: m.customerType,
								cellTooltip: true,
								width: 120
							}),
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.customerGrid.column.ISLEASER,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.customerGrid.column.ISLEASER_TOOLTIP,
								metadata: m.isLeaser,
								cellTooltip: true,
								width: 100,
								iconMapper: PSAFS.IconClassMap,
								iconOnly: true
							}),
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.customerGrid.column.CARETYPE,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.customerGrid.column.CARETYPE_TOOLTIP,
								metadata: m.careType,
								cellTooltip: true,
								width: 120
							}),
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.customerGrid.column.OWNERUSERNAME,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.customerGrid.column.OWNERUSERNAME_TOOLTIP,
								metadata: m.ownerUserName,
								cellTooltip: true,
								width: 125
							})
						]
					}
				},
				{
					html: '<b>' + PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.fieldSet.PROTOCOLS + '</b>',
					margin: '10 0 0 0'
				},
				{
					xtype: 'bcGridPanel',
					enableColumnMove: false,
					enableColumnHide: false,
					minHeight: 200,
					width: 1330,
					border: true,
					bind: {
						store: '{recipientStore}',
						selection: '{selectedRecipient}'
					},
					tbar: [
						PSAFS.component.Button.createButtonNew({
							text: undefined,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
							handler: 'onNewRecipient',
							hidden: true,
							bind: {
								permissionLevel: '{customerRecipientData.bonusProtocolAddingPermissionLevel}'
							}
						}),
						PSAFS.component.Button.createButtonDelete({
							modeBehavior: undefined,
							text: undefined,
							handler: 'onRecipientRemove',
							hidden: true,
							bind: {
								behavior: '{deleteRecipientButtonBehavior}'
							}
						})
					],

					columns: function () {
						const m = PSAFS.modelGen.bonus.customer.BonusProtocolItemOTOModel.metadata,
							getCol = BC.utils.ClassicGridUtils.getColumnByType;

						return [
							{ xtype: 'rownumberer' },
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.PROTOCOLCODE,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.PROTOCOLCODE_TOOLTIP,
								metadata: m.protocolCode,
								cellTooltip: true,
								width: 145
							}),
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.PROTOCOLTYPENAME,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.PROTOCOLTYPENAME_TOOLTIP,
								metadata: m.protocolTypeName,
								cellTooltip: true,
								width: 160
							}),
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.PROTOCOLLEVEL,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.PROTOCOLLEVEL_TOOLTIP,
								metadata: m.protocolLevel,
								cellTooltip: true,
								width: 100
							}),
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.PROTOCOLSALESTYPE,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.PROTOCOLSALESTYPE_TOOLTIP,
								metadata: m.protocolSalesType,
								cellTooltip: true,
								width: 110,
							}),
							/*getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.PROTOCOLCODE1,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.PROTOCOLCODE_TOOLTIP1,
								metadata: m.,
								cellTooltip: true,
								width: 120
							}),*/
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.PROMOCODES,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.PROMOCODES_TOOLTIP,
								metadata: m.promoCodes,
								cellTooltip: true,
								width: 130,
							}),
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.TARGETCARCOUNT,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.TARGETCARCOUNT_TOOLTIP,
								metadata: m.targetCarCount,
								cellTooltip: true,
								width: 90
							}),
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.CARCOUNT,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.CARCOUNT_TOOLTIP,
								metadata: m.currentCarCount,
								cellTooltip: true,
								width: 90
							}),
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.OWNERUSERNAME,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.OWNERUSERNAME_TOOLTIP,
								metadata: m.ownerUserName,
								cellTooltip: true,
								width: 100,
							}),
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.VALIDSINCE,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.VALIDSINCE_TOOLTIP,
								metadata: m.validSince,
								cellTooltip: true,
								width: 90
							}),
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.VALIDUNTIL,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.VALIDUNTIL_TOOLTIP,
								metadata: m.validUntil,
								cellTooltip: true,
								width: 90
							}),
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.PROTOCOLSTATE,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.PROTOCOLSTATE_TOOLTIP,
								metadata: m.protocolState,
								cellTooltip: true,
								width: 80,
							}),
							getCol({
								text: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.EXPORTED,
								tooltip: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.protocolGrid.column.EXPORTED_TOOLTIP,
								metadata: m.exported,
								cellTooltip: true,
								width: 110,
								iconMapper: PSAFS.IconClassMap,
								iconOnly: true
							})
						]
					}
				},
				{
					xtype: 'fieldset',
					title: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.fieldset.tri_partite_business.TITLE,
					layout: {
						type: 'vbox',
						align: 'stretch'
					},
					defaults: {
						labelWidth: 120,
						width: 320
					},
					hidden: true,
					bind: {
						permissionLevel: '{customerRecipientData.tripartiteSalesInclusionTypeFieldPermissionLevel}'
					},
					items: [
						{
							xtype: 'bcCheckBox',
							reference: 'triPartiteBusinessCheckbox',
							boxLabel: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.fieldset.tri_partite_business.BOXLABEL,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							listeners: {
								change: 'onTriPartiteBusinessCheckbox'
							},
							bind: {
								value: '{triPartiteBusinessCheckboxValue}'
							}
						},
						{
							xtype: 'bcLocalizedEnumCombo',
							reference: 'triPartiteBusinessCombo',
							fieldLabel: PSAFS.i18n.text.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTab.fieldset.tri_partite_business.COMBOBOX,
							enumName: PSAFS.EnumMetadata.bonus.BonusTripartiteSalesInclusionType.systemName,
							bind: {
								behavior: '{triPartiteBusinessComboBehaviour}'
							},
							allowBlank: false,
							addEmptyValue: false,
						}
					]
				}
			]
		}
	]
});