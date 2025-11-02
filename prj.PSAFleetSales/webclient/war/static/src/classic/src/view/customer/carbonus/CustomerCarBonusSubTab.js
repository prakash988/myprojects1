/**
 * Customer car bonus sub tab
 *
 * @author adam.dressler
 * @since 14.02.2018
 */
Ext.define('PSAFS.view.customer.carbonus.CustomerCarBonusSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerCarBonusSubTab',

	requires: [
		'Ext.toolbar.Separator',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.view.customer.carbonus.CustomerCarBonusSubTabController',
		'PSAFS.view.customer.carbonus.CustomerCarBonusSubTabViewModel',
		'PSAFS.view.customer.carbonus.utils.CustomerCarBonusApplicationDetailDialog',
		'PSAFS.view.customer.carbonus.utils.CustomerCarBonusGrid'
	],

	viewModel: { type: 'psafsCustomerCarBonusSubTabViewModel' },
	controller: /* */ 'psafsCustomerCarBonusSubTabController',

	//carBonusDetailDialog --------------------------------------------------------------------------------------
	carBonusDetailDialogCfg: {
		xtype: 'psafsCustomerCarBonusApplicationDetailDialog',
		viewModel: {
			data: {
				carBonusApplicationId: null
			}
		}
	},

	/**
	 * @return {PSAFS.view.customer.carbonus.utils.CustomerCarBonusApplicationDetailDialog} exceptionDialog instance
	 */
	getCarBonusDialog: function () {
		if (!this.carBonusDetailDialog || (this.carBonusDetailDialog && this.carBonusDetailDialog.destroyed)) {
			this.carBonusDetailDialog = this.add(this.carBonusDetailDialogCfg);
		}

		return this.carBonusDetailDialog;
	},

	title: PSAFS.i18n.text.car.title.CARBONUSAPPLICATIONS,

	closable: false,

	modeHolder: true,
	bind: {
		mode: '{carBonusMode}'
	},

	listeners: {
		activate: 'onActivateRefresh'
	},

	items: [
		{
			xtype: 'psafsCustomerCarBonusGrid',
			reference: 'CustomerCarBonusGrid',
			bind: {
				gridConfig: '{gridConfig}',
				store: '{customerCarBonusStoreDetail}',
				selection: '{carBonusSelection}'
			},
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonDetail({
						handler: 'onBtnDetail',
						disabled: true,
						bind: {
							disabled: '{!carBonusSelection}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			listeners: {
				itemdblclick: 'onBtnDetail'
			}
		}
	]
});