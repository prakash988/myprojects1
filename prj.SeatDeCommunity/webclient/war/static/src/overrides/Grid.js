/**
 * Grid override: hide column's menu globally
 *
 * @author petr.darbujan
 * @since 17.06.2019
 */
Ext.define('SDSC.overrides.Grid', {
	override: 'BC.grid.Grid',

	columnMenu: null,
	columnResize: false

});