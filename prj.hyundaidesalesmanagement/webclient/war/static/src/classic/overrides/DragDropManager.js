/**
 * To fix the problem with draggable grid. Texts gets selected while we move mouse to drag the rows. Its a reported bug in some versions of Ext when running in Chrome browser.
 * This is a temporary fix.
 *
 * @author Sreeraj Rajappan
 * @since 15-10-2018
 */
Ext.define('HDSM.overrides.DragDropManager', {}, function () {
	Ext.apply(Ext.dd.DragDropManager, {
		stopEvent: function (e) {
			if (this.stopPropagation) {
				e.stopPropagation();
			}
			if (this.preventDefault) {
				e.preventDefault();
			}
		}
	});
});