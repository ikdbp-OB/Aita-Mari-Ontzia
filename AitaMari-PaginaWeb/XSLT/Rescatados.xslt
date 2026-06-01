<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
    xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" indent="yes" encoding="UTF-8"/>
    <xsl:template match="/">
        <html>
            <head>
                <title>Rescatados</title>
                <style>
                    body {
                    margin: 0;
                    font-family: 'Plus Jakarta Sans', sans-serif;
                    background-color: #f8f9fa;
                    text-align: center;
                    }
                    
                    h1 {
                    color: #379EFF;
                    margin-top: 40px;
                    }
                    
                    .navbar {
                    background: #6ab7ff;
                    padding: 20px;
                    box-shadow: 0 4px 12px rgba(0,0,0,0.2);
                    color: white;
                    font-size: 20px;
                    font-weight: bold;
                    }
                    
                    .contenedor {
                    max-width: 900px;
                    margin: 50px auto;
                    padding: 20px;
                    }
                    
                    .card {
                    background: white;
                    border-radius: 15px;
                    padding: 30px;
                    margin: 30px 0;
                    box-shadow: 0 8px 20px rgba(0,0,0,0.1);
                    border-top: 6px solid #379EFF;
                    transition: transform 0.3s ease, box-shadow 0.3s ease;
                    }
                    
                    .card:hover {
                    transform: translateY(-8px);
                    box-shadow: 0 15px 30px rgba(55,158,255,0.3);
                    }
                    
                    .campo {
                    margin: 12px 0;
                    font-size: 16px;
                    }
                    
                    .label {
                    font-weight: bold;
                    color: #379EFF;
                    }
                    
                    footer {
                    background: #6ab7ff;
                    color: white;
                    padding: 20px;
                    margin-top: 50px;
                    }
                </style>
            </head>
            <body>
                <div class="navbar">
                    Sistema de Gestión de Rescatados
                </div>
                <h1>Lista de Personas Rescatadas</h1>
                <div class="contenedor">  
                    <xsl:for-each select="Rescatados/Rescatado">
                        <div class="card">
                            <div class="campo">
                                <span class="label">ID Rescatado:</span>
                                <xsl:value-of select="IDRescatado"/>
                            </div>
                            
                            <div class="campo">
                                <span class="label">Pasaporte:</span>
                                <xsl:value-of select="NumPasaporte"/>
                            </div>
                            
                            <div class="campo">
                                <span class="label">Nombre Completo:</span>
                                <xsl:value-of select="Nombre"/> 
                                <xsl:text> </xsl:text>
                                <xsl:value-of select="Apellidos"/>
                            </div>
                            
                            <div class="campo">
                                <span class="label">Fecha de Nacimiento:</span>
                                <xsl:value-of select="FecNac"/>
                            </div>
                            
                            <div class="campo">
                                <span class="label">Género:</span>
                                <xsl:value-of select="Genero"/>
                            </div>
                            
                            <div class="campo">
                                <span class="label">País:</span>
                                <xsl:value-of select="Pais"/>
                            </div>
                            
                            <div class="campo">
                                <span class="label">ID Rescate:</span>
                                <xsl:value-of select="IDRescate"/>
                            </div>
                            
                        </div>
                    </xsl:for-each>
                    
                </div>
                
            </body>
        </html>
        
    </xsl:template>
</xsl:stylesheet>