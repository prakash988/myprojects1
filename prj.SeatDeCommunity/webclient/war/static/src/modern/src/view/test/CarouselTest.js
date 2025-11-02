/**
 * CarouselTest
 *
 * @author Sreeraj Rajappan
 * @since 20-11-2018
 */
Ext.define('SDSC.view.test.CarouselTest', {
    extend: 'SDSC.component.view.AbstractView',
	alias: 'widget.sdscCarouselTest',

	requires: [
		'SDSC.view.test.Search',
		'SDSC.view.test.testWidgets.TmpTestFilterFavoritesWidget',
		'SDSC.view.test.testWidgets.TmpTestFilterFilterResultAWidget',
		'SDSC.view.test.testWidgets.TmpTestFilterQueryWidget',
		'SDSC.view.test.testWidgets.TmpTestFilterResultBWidget'
	]

});