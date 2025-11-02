/**
 * DealerSelectionDialog
 *
 * @author Sreeraj Rajappan
 * @since 26-02-2018
 */
Ext.define('PSAFS.view.common.dealer.DealerSelectionDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsDealerSelectionDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.view.common.dealer.DealerSelectionDialogController',
		'PSAFS.view.common.dealer.DealerSelectionDialogViewModel'
	],

	viewModel: {type: 'psafsDealerSelectionDialogViewModel'},
	controller: 'psafsDealerSelectionDialogController',

	width: 500,
	height: 140,
	closable: false,
	constrain: true,
	modal: true,
	resetOnShow: false,

	modeHolder: true,
	autoForceMode: true,
	bind: {
		mode: '{dialogMode}'
	},
	validateOnShow: true,
	listeners: {
		show: 'onShow'
	},

	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,
		trackResetOnLoad: true,
		buttons: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onOk',
				formBind: true
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
			}),
			PSAFS.component.Button.createButtonClose({
				handler: 'onCloseDialog',
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		bodyStyle: 'background-color: #f1f1f1;',
		defaults: {
			labelWidth: 100,
			height: 22,
			margin: '3 0 0 0',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly
		},
		items: [{
			xtype: 'bcKeyValueCombo',
			width: '100%',
			editable: true,
			hideTrigger: true,
			minChars: 3,
			defaultBindProperty: 'selection',
			labelStyle: 'text-align: left; padding-top: 2px !important;',
			queryParam: 'query',
			allowBlank: false,
			bind: {
				store: '{dealerSelectionStore}',
				selection: '{selectedDealerItem}'
			},
			listeners: {
				select: 'onDealerSelect'
			}
		}]
	}
});