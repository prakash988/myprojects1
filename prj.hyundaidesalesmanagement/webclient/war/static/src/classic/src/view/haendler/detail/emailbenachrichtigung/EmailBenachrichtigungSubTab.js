/**
 * Retail-Forecasting - Forecasting subtab
 *
 * @author roman.klimes
 * @since 04.05.2020
 */
Ext.define('HDSM.view.haendler.detail.emailbenachrichtigung.EmailBenachrichtigungSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.hdsmEmailBenachrichtigungSubTab',

	requires: [
		'BC.component.Button',
		'BC.component.FormDialogWindow',
		'BC.component.form.TextField',
		'BC.component.grid.GridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'HDSM.modelGen.haendler.HaendlerEmailRegistrationItemOTOModel',
		'HDSM.view.haendler.detail.emailbenachrichtigung.EmailBenachrichtigungSubTabController',
		'HDSM.view.haendler.detail.emailbenachrichtigung.EmailBenachrichtigungSubTabViewModel'
	],

	controller: 'hdsmEmailBenachrichtigungSubTabController',
	viewModel: {
		type: 'hdsmEmailBenachrichtigungSubTabViewModel'
	},

	layout: 'fit',

	title: HDSM.i18n.text.EMAIL_BENACHRICHTIGUNG,

	modeHolder: true,
	bind: {
		mode: '{slaveTabMode}'
	},

	listeners: {
		render: 'onRefresh'
	},

	dockedItems: [{
		xtype: 'toolbar',
		dock: 'top',
		items: [
			BC.component.Button.createButtonNew({
				text: null,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
				handler: 'onNewEmailBenachrichtigung'
			}),
			BC.component.Button.createButtonDelete({
				text: null,
				modeBehavior: undefined,
				hidden: true,
				handler: 'onDeleteEmailBenachrichtigung',
				bind: {
					disabled: '{!selectedRecord}',
					hidden: '{btnHidden}'
				}
			}),
			BC.component.Button.createButtonEdit({
				text: null,
				modeBehavior: undefined,
				hidden: true,
				handler: 'onEditEmailBenachrichtigung',
				bind: {
					disabled: '{!selectedRecord}',
					hidden: '{btnHidden}'
				}
			}),

			{ xtype: 'tbseparator', margin: '0 4', modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly },

			BC.component.Button.createButtonEdit({
				handler: 'onEdit',
				modeBehavior: null,
				hidden: true,
				bind: {
					modeBehavior: '{modifySubtab}'
				}
			}),
			BC.component.Button.createButtonSave({
				handler: 'onSave',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			}),
			BC.component.Button.createButtonCancel({
				handler: 'onEditCancel',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
			})
		]
	}],

	lazyItems: [{
		xtype: 'bcFormDialogWindow',
		lazyConfigName: 'emailDetailDialog',
		title: HDSM.i18n.text.EMAIL,
		constrain: true,
		modal: true,
		form: {
			bindToRecord: 'selectedRecord',
			items: [
				{
					xtype: 'bcTextField',
					name: 'Email',
					width: 450,
					allowBlank: false,
					metadata: HDSM.modelGen.haendler.HaendlerEmailRegistrationItemOTOModel.metadata.email,
					vtype: 'email'
				}
			],
			buttons: [
				BC.component.Button.createButtonSave({
					text: 'OK',
					formBind: true,
					handler: 'onDialogSave'
				}),
				'->',
				BC.component.Button.createButtonCancel({
					handler: 'onDialogCancel'
				})
			]
		}
	}],

	items: [
		{
			xtype: 'bcGridPanel',
			reference: 'emailGridPanel',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}'
			},
			flex: 1,
			columns: function () {
				var metaData = HDSM.modelGen.haendler.HaendlerEmailRegistrationItemOTOModel.metadata,
					getCol = function (columnCfg) {
						return BC.utils.ClassicGridUtils.getColumnByType(Ext.apply({ menuDisabled: true, sortable: false }, columnCfg))
					};

				return [
					getCol({
						text: HDSM.i18n.text.EMAIL,
						metadata: metaData.email,
						width: 500
					})
				]
			}
		}
	]
});
