/**
 * Grid Tool Box Plugin
 *
 * @author petr.darbujan
 * @since 05.12.2022
 */
Ext.define('PSAFS.component.grid.plugin.GridToolboxPlugin', {
	extend: 'Ext.plugin.Abstract',
	alias: 'plugin.psafsGridToolboxPlugin',

	requires: [
		'Ext.toolbar.Toolbar'
	],

	config: {

		/**
		 * A custom toolbox content - typically button or an array of buttons
		 * If it si null or empty then the whole toolbox will be omitted (not rendered)
		 * @cfg {Ext.Component | Ext.Component[] | null}
		 */
		tools: null
	},

	init: function (grid) {

		if (this.getTools()) {
			var me = this,
				tt = grid.getDockedItems('toolbar[dock="top"]'),
				toolbar = null;

			if (tt.length === 0) {
				toolbar = grid.addDocked({
					xtype: 'toolbar',
					dock: 'top'
				})[0];
			} else {
				toolbar = tt[0];
			}

			var i = toolbar.items.findIndexBy(function (item) {
				return item.isFill;
			});
			toolbar.insert(i, this.getTools());
		}


	},
});