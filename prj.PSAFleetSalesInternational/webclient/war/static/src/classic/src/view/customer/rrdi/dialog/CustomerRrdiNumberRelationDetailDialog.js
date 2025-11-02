/**
 * RrdiNumberRelation Dialog
 *
 * @author petr.darbujan
 * @since 31.10.2020
 */
Ext.define('PSAFS.view.customer.rrdi.dialog.CustomerRrdiNumberRelationDetailDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCustomerRrdiNumberRelationDetailDialog',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.DisplayField',
		'BC.component.form.KeyValueCombo',
		'BC.utils.BehaviorUtils',
		'Ext.container.Container',
		'Ext.form.FieldContainer',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.Table',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerRrdiNumberRelationDetailOTOModel',
		'PSAFS.view.customer.rrdi.dialog.CustomerRrdiNumberRelationDetailDialogController',
		'PSAFS.view.customer.rrdi.dialog.CustomerRrdiNumberRelationDetailDialogViewModel'
	],

	uses: [
		'BC.EnumMetadata'
	],

	controller: /*  */ 'psafsCustomerRrdiNumberRelationDetailDialogController',
	viewModel: { type: 'psafsCustomerRrdiNumberRelationDetailDialogViewModel' },

	modal: true,
	modeHolder: true,

	bind: {
		mode: '{dialogMode}',
		title: '{dialogTitle}'
	},
	width: 1000,

	form: {
		xtype: 'bcFormPanel',
		bindToRecord: 'relationDetail',
		markEditableFields: true,
		trackResetOnLoad: false,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},

		bbar: [
			PSAFS.component.Button.createButtonRefresh({
				modeBehavior: null,
				handler: 'onNewRelation',
				hidden: true,
				bind: {
					behavior: '{linkedCustomerBehavior}'
				}
			}),
			'->',
			PSAFS.component.Button.createButtonDetail({
				text: PSAFS.i18n.text.OPEN_EXISTING_RELATION,
				modeBehavior: null,
				handler: 'onOpenExistingRelation',
				hidden: true,
				bind: {
					behavior: '{linkedCustomerBehavior}'
				}
			}),
			PSAFS.component.Button.createButtonSave({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForCreateOnly,
				handler: 'onRrdiNumberRelationCreate',
				formBind: true,

				bind: {
					behavior: '{saveButtonBehavior}'
				}

			}),
			PSAFS.component.Button.createButton({
				text: PSAFS.i18n.text.DEACTIVATE,
				handler: 'onRrdiNumberRelationDeactivate',
				hidden: true,
				bind: {
					behavior: '{deactivationBehavior}'
				}
			}),
			PSAFS.component.Button.createButtonClose({
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll,
				handler: 'onClose'

			})
		],

		items: [
			{
				xtype: 'fieldset',
				bind: {
					hidden: '{fieldSetHidden}'
				},
				title: PSAFS.i18n.text.ASSIGN_RRDI_CODE,
				width: '100%',
				height: 150,
				maxHeight: 150,
				items: [
					{
						xtype: 'container',
						layout: {
							type: 'hbox'
						},
						items: [
							{
								xtype: 'box',
								bind: {
									html: '{infoText}'
								},
								margin: '0 40 0 0 '

							},
							{
								xtype: 'container',
								pack: 'end',
								flex: 1,
								layout: {
									type: 'vbox',
									align: 'stretch'
								},
								items: [
									{
										xtype: 'bcKeyValueCombo',
										fieldLabel: PSAFS.i18n.text.SELECT_BRAND,
										labelWidth: 110,
										allowBlank: false,
										bind: {
											value: '{mandantId}',
											store: '{mandantStore}'
										},
										listeners: {
											select: 'onBrandSelect'
										}

									},
									{
										xtype: 'bcKeyValueCombo',
										reference: 'rrdiNumberCombobox',
										queryParam: 'searchPattern',
										minChars: 3,
										required: true,
										allowBlank: true,
										hideTrigger: true,
										queryCaching: false,
										forceSelection: true,
										msgTarget: 'under',
										bind: {
											selection: '{selectedRrdiMember}',
											store: '{rrdiNumberStore}',
											hidden: '{!mandantId}'
										},
										listeners: {
											select: 'onRrdiMemberSelect'
										},
										validator: function (value) {
											/** $type {PSAFS.customer.CustomerRrdiNumberRelationDetailOTO} */
											const relationDetail = this.lookupViewModel().get('relationDetail');

											if (Ext.isEmpty(value) || Ext.isEmpty(relationDetail)) {
												return this.blankText;
											}
											return (relationDetail && BC.utils.BehaviorUtils.isEnabled(relationDetail.viewLinkedCustomerPermissionLevel))
												? relationDetail.message
												: true;
										},
										emptyText: PSAFS.i18n.text.ENTER_PART_OF_THE_RRDI_NAME_ZIP_CITY_FISCAL_CODE_OR_SHORTCUT,

										tpl: Ext.create('Ext.XTemplate',
											'<tpl for=".">',
											'<div class="x-boundlist-item" style="margin:7px 0px;border-bottom:1px solid #f0f0f0;">',
											'<tpl if="rrdiNumberUsed">',
											'<span style="color:#ccc;"> {text}</span>',
											'<tpl else>',
											'{text}',
											'</tpl>',
											'</div>',
											'</tpl>'
										)
									}
								]
							}
						]
					}
				]
			},
			{
				xtype: 'container',
				layout: {
					type: 'table',
					columns: 3
				},
				defaults: {
					xtype: 'bcDisplayField',
					labelWidth: 100
				},
				items: [
					{
						fieldLabel: PSAFS.i18n.text.RRDI_CODE,
						metadata: PSAFS.modelGen.customer.CustomerRrdiNumberRelationDetailOTOModel.metadata.rrdiNumber,
						width: 300
					},
					{
						fieldLabel: PSAFS.i18n.text.BRAND_CODE,
						metadata: PSAFS.modelGen.customer.CustomerRrdiNumberRelationDetailOTOModel.metadata.mandantCode,
						width: 300
					},
					{
						fieldLabel: PSAFS.i18n.text.BRAND,
						metadata: PSAFS.modelGen.customer.CustomerRrdiNumberRelationDetailOTOModel.metadata.mandant,
						renderer: 'mandantRenderer',
						width: 375
					},

					{
						fieldLabel: PSAFS.i18n.text.FISCAL_CODE,
						metadata: PSAFS.modelGen.customer.CustomerRrdiNumberRelationDetailOTOModel.metadata.fiscalCode
					},
					{
						fieldLabel: PSAFS.i18n.text.SHORTCUT,
						metadata: PSAFS.modelGen.customer.CustomerRrdiNumberRelationDetailOTOModel.metadata.shortName
					},
					{
						xtype: 'bcDisplayField',
						fieldLabel: PSAFS.i18n.text.STREET__NO,
						metadata: PSAFS.modelGen.customer.CustomerRrdiNumberRelationDetailOTOModel.metadata.street,
						width: 375,
					},
					{
						fieldLabel: PSAFS.i18n.text.COM_NAME,
						metadata: PSAFS.modelGen.customer.CustomerRrdiNumberRelationDetailOTOModel.metadata.commercialName,
						colspan: 2,
					},
					{
						xtype: 'fieldcontainer',
						fieldLabel: PSAFS.i18n.text.ZIP__CITY,
						layout: { type: 'hbox' },
						width: 375,
						items: [
							{
								xtype: 'bcDisplayField',
								metadata: PSAFS.modelGen.customer.CustomerRrdiNumberRelationDetailOTOModel.metadata.zip,
								width: '20%'
							},
							{
								xtype: 'bcDisplayField',
								metadata: PSAFS.modelGen.customer.CustomerRrdiNumberRelationDetailOTOModel.metadata.city,
								tooltip: true,
								width: '80%'
							}
						]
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
						minWidth: 250,
						defaults: {
							xtype: 'bcDisplayField',
							labelWidth: 200,
							height: 30
						},
						items: [
							{
								fieldLabel: PSAFS.i18n.text.ARCAD_TERMINATION_DATE,
								metadata: PSAFS.modelGen.customer.CustomerRrdiNumberRelationDetailOTOModel.metadata.rrdiTerminatedAt

							},
							{
								fieldLabel: PSAFS.i18n.text.RELATION_CREATED,
								metadata: PSAFS.modelGen.customer.CustomerRrdiNumberRelationDetailOTOModel.metadata.createdAt
							},
							{
								xtype: 'bcCheckBox',
								boxLabel: PSAFS.i18n.text.ACTIVE,
								metadata: PSAFS.modelGen.customer.CustomerRrdiNumberRelationDetailOTOModel.metadata.active,
								boxLabelAlign: 'after',
								margin: '0 0 0 210',
								modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
								fieldStyle: 'float:right;'
							}
						]
					}
				]
			},
			{
				xtype: 'container',
				hidden: true,
				bind: {
					behavior: '{sharedRelationBehavior}'
				},
				layout: {
					type: 'hbox'
				},
				width: '100%',
				items: [
					{
						xtype: 'box',
						width: '50%'
					},
					{
						xtype: 'box',
						style: {
							color: 'red'
						},
						layout: {
							pack: 'end'
						},
						width: '50%',
						html: PSAFS.i18n.text.customerRrdiNumberRelationDetailDialog.SHARED_RELATION_TEXT
					}
				]
			}
		]
	}
});
