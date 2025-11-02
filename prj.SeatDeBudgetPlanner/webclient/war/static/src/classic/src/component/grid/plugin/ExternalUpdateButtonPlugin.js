/**
 * external update button plugin
 *
 * @author priyanka.khatawate
 * @since 19-05-2020
 */
Ext.define('SDBP.component.grid.plugin.ExternalUpdateButtonPlugin', {
	extend: 'Ext.AbstractPlugin',
	alias: 'plugin.sdbpExternalUpdateButtonPlugin',

	requires: [
		'BC.utils.RequestUtils',
		'BC.utils.TaskUtils',
		'Ext.button.Button',
		'Ext.toolbar.Toolbar',
		'SDBP.i18n'
	],

	config: {
		/**
		 * @cfg {Ext.Button} button - config that will be applied on the button in grid's toolbar
		 */
		externalUpdateButton: null
	},

	init: function (grid) {
		if (!grid.isXType('grid')) {
			throw this.ptype + ' can be used on grids only!'
		}

		this.addExternalUpdateButton(grid);
	},

	onBtnUpdate: function () {
		var comp = this.getCmp(),
			vm = comp.lookupViewModel(),
			params = { promoteActionId: vm.get('promoteActionId') };

		BC.utils.TaskUtils.runAsyncTaskProcess({
			statusInterval: 3000,
			refreshType: 'wait',
			requestConfig: {
				url: 'promoteAction/updateExternalData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			},
			processTitle: SDBP.i18n.text.common.text.TASK_RUNNING,
			finishCallbackFn: function (result, success) {
				if (success) {
					comp.getStore().reload();
				}
			}
		});
	},

	addExternalUpdateButton: function (grid) {
		var toolbarItems = [
			'-',
			Ext.apply(
				{},
				{
					xtype: 'button',
					iconCls: 'btn-icon-sync',
					text: SDBP.i18n.text.NEU_BERECHNEN,
					listeners: {
						click: { fn: this.onBtnUpdate, scope: this }
					}
				},
				this.getExternalUpdateButton()
			)
		];


		var tt = grid.getDockedItems('toolbar[dock="top"]');

		if (tt.length > 0) {
			// Insert last before the `fill`...
			// In case there is no `fill` the index is `-1`. This means the insert method will insert the items last.
			var i = tt[0].items.findIndexBy(function (item) {
				return item.isFill;
			});
			tt[0].insert(i, toolbarItems);
		} else {
			grid.addDocked({
				xtype: 'toolbar',
				dock: 'top',
				items: toolbarItems
			});
		}
	}
});
