$path = 'C:\Users\nik20\AppData\Local\Temp\docx_extracted\word\document.xml'
$xml = [xml](Get-Content $path -Raw)
$ns = @{w='http://schemas.openxmlformats.org/wordprocessingml/2006/main'}
$nodes = Select-Xml -Xml $xml -Namespace $ns -XPath '//w:t'
foreach ($n in $nodes) {
    $n.Node.InnerText
}
