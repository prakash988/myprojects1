/**
 * Request Message Data Viewer
 *
 * @author bretislav.kindl
 * @since 01.09.2022
 */
Ext.define('PSAFS.component.dataViewer.RequestMessageDataViewer', {
	extend: 'Ext.Component',
	alias: 'widget.psafsRequestMessageDataViewer',

	margin: 20,
	width: '100%',
	minHeight: 50,
	tpl: new Ext.XTemplate(
		'<div class="request-message-data-viewer">' +
		'<span class="msg-text-wrap">' +
		'<span class="msg-text-line">{msgHeaderLine}</span>' +
		'<span class="msg-text-line">{msgText}</span>' +
		'<span class="msg-document-line">{msgDocuments}</span>' +
		'</span>' +
		'</div>'
		),
});