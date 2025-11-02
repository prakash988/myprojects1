/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 20.11.2018
 */
Ext.define('SDSC.view.test.LayoutTest', {
	extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscLayoutTest',

	requires: [
		'Ext.layout.HBox',
		'SDSC.view.test.Search',
		'SDSC.view.test.testWidgets.TmpTestFilterFavoritesWidget',
		'SDSC.view.test.testWidgets.TmpTestFilterFilterResultAWidget',
		'SDSC.view.test.testWidgets.TmpTestFilterQueryWidget',
		'SDSC.view.test.testWidgets.TmpTestFilterResultBWidget'
	]
});