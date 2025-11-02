/**
 * External System Log Row Expander Plugin
 *
 * @author bretislav.kindl
 * @since 10.06.2021
 */
Ext.define('PSAFS.view.common.component.external.ExternalSystemLogRowExpanderPlugin', {
	extend: 'Ext.grid.plugin.RowExpander',
	alias: 'plugin.psafsExternalSystemLogRowExpanderPlugin',

	columnWidth: 32,

	getHeaderConfig: function () {
		var defaultIconColumnCfg = this.superclass.getHeaderConfig.apply(this, arguments),
		rowExpanderVisibilityFn = this.rowExpanderVisibilityFn;

			defaultIconColumnCfg.oldRenderer = defaultIconColumnCfg.renderer;

		defaultIconColumnCfg.renderer = function (value, gridcell, record) {
			if (rowExpanderVisibilityFn(value, gridcell, record)) {
				return defaultIconColumnCfg.oldRenderer(value, gridcell, record);
			}
		}
		return defaultIconColumnCfg;
	},

	rowExpanderVisibilityFn: function (value, gridcell, record){
		return true;
	}

	}
);