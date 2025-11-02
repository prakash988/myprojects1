/**
 * CustomerPersonCareSubTab
 *
 * @author Sreeraj Rajappan
 * @since 30-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonCareSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerPersonCareSubTab',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.ComboBox',
		'BC.component.form.DisplayField',
		'BC.component.grid.GridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerPersonDetailOTOModel',
		'PSAFS.modelGen.system.UserKeyValueOTOModel',
		'PSAFS.view.common.partner.CustomerPersonCareSubTabController',
		'PSAFS.view.common.partner.CustomerPersonCareSubTabViewModel'
	],

	viewModel: { type: 'psafsCustomerPersonCareSubTabViewModel' },
	controller: 'psafsCustomerPersonCareSubTabController',

	title: PSAFS.i18n.text.customer.person.title.CARE,

	closable: false,
	modeHolder: true,
	bind: {
		mode: '{dialogMode}'
	},

	lazyItems: [
		{
			xtype: 'bcFormDialogWindow',
			title: PSAFS.i18n.text.customer.person.field.label.RESPONSIBLE_PERSON,
			lazyConfigName: 'responsibleUserDialog',
			width: 420,
			height: 150,
			modal: true,
			validateOnShow: true,
			listeners: {
				show: 'onShow'
			},
			form: {
				requiredFieldMarker: '',
				buttons: [
					PSAFS.component.Button.createButtonOk({
						handler: 'onResponsibleUserDialogOk',
						disabled: true,
						formBind: true
					}),
					PSAFS.component.Button.createButtonCancel({
						handler: 'onResponsibleUserDialogCancel'
					})
				],
				items: [
					{
						xtype: 'bcComboBox',
						fieldLabel: PSAFS.i18n.text.customer.person.field.label.RESPONSIBLE_PERSON,
						emptyText: PSAFS.i18n.text.customer.person.finding.text.EMPTYTEXT,
						editable: true,
						forceSelection: true,
						hideTrigger: true,
						minChars: 3,
						width: '100%',
						labelWidth: 120,
						allowBlank: false,
						queryParam: 'query',
						name: 'responsiblePersonDlgCombo',
						bind: {
							store: '{responsiblePersonStore}',
							selection: '{selectedResponsibleUser}'
						}
					}
				]
			}
		}
	],

	listeners: {
		render: 'onRefresh'
	},

	padding: 10,

	items: [
		{
			xtype: 'container',
			scrollable: true,
			maxHeight: 85,
			layout: {
				type: 'hbox'
			},
			items: [
				{
					xtype: 'fieldset',
					flex: 1,
					height: 75,
					title: '<strong>' + PSAFS.i18n.text.customer.care.field.label.KEYACCOUNTMANAGER + '</strong>',
					margin: '10 0 0 0',
					padding: '0 10',
					layout: {
						type: 'vbox'
					},
					defaults: {
						height: 20,
						labelWidth: 120,
						margin: '15 0'
					},
					items: [
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
							metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.responsibleSalesAreaKamUser,
							renderer: function (val) {
								return Ext.isObject(val) ? val.text : val;
							}
						}
					]
				},
				{
					xtype: 'fieldset',
					flex: 1,
					height: 75,
					title: '<strong>' + PSAFS.i18n.text.customer.care.title.B2B_CUSTOMER_CARE + '</strong>',
					margin: '10 0 0 17',
					padding: '0 10',
					layout: {
						type: 'vbox'
					},
					defaults: {
						labelWidth: 120,
						margin: '15 0'
					},
					items: [
						{
							xtype: 'bcDisplayField',
							fieldLabel: PSAFS.i18n.text.common.field.label.B2B_USER,
							metadata: PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata.responsibleSalesAreaB2bUser,
							renderer: function (val) {
								return Ext.isObject(val) ? val.text : val;
							}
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
			maxHeight: 245,
			items: [
				{
					xtype: 'fieldset',
					width: '100%',
					title: '<strong>' + PSAFS.i18n.text.customer.person.field.label.RESPONSIBLE_USERS + '</strong>',
					margin: '10 0 0 0',
					padding: '10',
					minHeight: 220,
					layout: {
						type: 'vbox'
					},
					items: [
						{
							xtype: 'bcGridPanel',
							bind: {
								store: '{responsibleUserGridStore}',
								selection: '{selectedResponsibleUser}'
							},
							cls: 'bordered-component',
							height: 171,
							width: '100%',
							tbar: [
								PSAFS.component.Button.createButtonNew({
									text: '',
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
									handler: 'onCreateResponsibleUser'
								}),
								PSAFS.component.Button.createButtonDelete({
									text: '',
									disabled: true,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
									handler: 'onDeleteResponsibleUser',
									bind: {
										disabled: '{!selectedResponsibleUser}'
									}
								})
							],
							columns: function () {
								var getCol = BC.utils.ClassicGridUtils.getColumnByType,
									fUserKeyValueOTO = PSAFS.modelGen.system.UserKeyValueOTOModel.metadata;

								return [
									getCol({
										text: PSAFS.i18n.text.common.field.label.FIRSTNAME,
										metadata: fUserKeyValueOTO.firstName,
										flex: 1
									}),
									getCol({
										text: PSAFS.i18n.text.common.field.label.LASTNAME,
										metadata: fUserKeyValueOTO.lastName,
										flex: 1
									}),
									getCol({
										text: PSAFS.i18n.text.customer.person.field.label.USER_ROLE,
										metadata: fUserKeyValueOTO.userRole,
										flex: 1
									})
								];
							}
						}
					]
				}
			]
		}
	]
});